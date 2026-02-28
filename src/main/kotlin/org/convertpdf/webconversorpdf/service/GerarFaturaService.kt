package org.convertpdf.webconversorpdf.service

import net.sf.jasperreports.engine.*
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource
import org.convertpdf.webconversorpdf.dto.FaturaGeradaPdfDto
import org.springframework.stereotype.Service
import java.io.ByteArrayOutputStream

@Service
class GerarFaturaService {

    fun gerar(dto: FaturaGeradaPdfDto): ByteArray {

        val inputStream = javaClass.getResourceAsStream("/reports/fatura.jrxml")
            ?: throw RuntimeException("JRXML não encontrado")

        val jasperReport = JasperCompileManager.compileReport(inputStream)

        val data = mapOf(
            "numeroFatura" to dto.fatura.id,

            "clienteNome" to dto.cliente.nome,
            "clienteDocumento" to dto.cliente.documento,
            "clienteEndereco" to "${dto.enderecoCliente.logradouro}, ${dto.enderecoCliente.numero}",

            "empresaNome" to dto.empresa.nome,
            "empresaCnpj" to dto.empresa.cnpj,

            "dataEmissao" to dto.fatura.dataPrevisao,
            "dataVencimento" to dto.fatura.dataVencimento,

            "valor" to dto.fatura.valor,

            "linhaDigitavel" to dto.pagamento.linhaDigitavel
        )

        val dataSource = JRBeanCollectionDataSource(listOf(data))

        val jasperPrint = JasperFillManager.fillReport(
            jasperReport,
            null,
            dataSource
        )

        val outputStream = ByteArrayOutputStream()

        JasperExportManager.exportReportToPdfStream(
            jasperPrint,
            outputStream
        )

        return outputStream.toByteArray()
    }
}
package org.convertpdf.webconversorpdf.service.build

import net.sf.jasperreports.engine.JREmptyDataSource
import net.sf.jasperreports.engine.JasperCompileManager
import net.sf.jasperreports.engine.JasperExportManager
import net.sf.jasperreports.engine.JasperFillManager
import net.sf.jasperreports.engine.data.JRMapCollectionDataSource
import org.convertpdf.webconversorpdf.dto.DadosLayout
import org.convertpdf.webconversorpdf.service.FaturaLayoutBuilder
import java.io.ByteArrayOutputStream

class DefaultLayoutBuilder(
    private val dados: DadosLayout
) : FaturaLayoutBuilder {
    override fun build(): ByteArray {
        val templateStream = javaClass.getResourceAsStream("/reports/default.jrxml")

        val jasperReport = JasperCompileManager.compileReport(templateStream)

        val parameters = HashMap<String, Any>()

        parameters["empresaNome"] = dados.empresaNome
        parameters["empresaDocumento"] = dados.empresaDocumento
        parameters["empresaEndereco"] = dados.empresaEndereco
        parameters["empresaCidadeEstado"] = dados.empresaCidadeEstado
        parameters["empresaCep"] = dados.empresaCep

        parameters["clienteNome"] = dados.clienteNome
        parameters["clienteDocumento"] = dados.clienteDocumento
        parameters["clienteEndereco"] = dados.clienteEndereco
        parameters["clienteCidadeEstado"] = dados.clienteCidadeEstado
        parameters["clienteCep"] = dados.clienteCep

        parameters["numeroFatura"] = dados.numeroFatura
        parameters["dataEmissao"] = dados.dataEmissao
        parameters["dataVencimento"] = dados.dataVencimento

        parameters["linhaDigitavel"] = dados.linhaDigitavel
        parameters["codigoBarras"] = dados.codigoBarras

        parameters["instrucoes"] = dados.instrucoes
        parameters["observacoes"] = dados.observacoes

        val itens = dados.itens.map {
            mapOf(
                "descricao" to it.descricao,
                "quantidade" to it.quantidade,
                "valorUnitario" to it.valorUnitario,
                "valorTotal" to it.valorTotal
            )
        }

        val dataSource = JRMapCollectionDataSource(itens)

        val jasperPrint =
            JasperFillManager.fillReport(
                jasperReport,
                parameters,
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
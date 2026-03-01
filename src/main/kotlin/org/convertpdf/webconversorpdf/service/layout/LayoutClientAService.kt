package org.convertpdf.webconversorpdf.service.layout

import net.sf.jasperreports.engine.JREmptyDataSource
import net.sf.jasperreports.engine.JasperCompileManager
import net.sf.jasperreports.engine.JasperExportManager
import net.sf.jasperreports.engine.JasperFillManager
import org.convertpdf.webconversorpdf.dto.FaturaPdfDto
import java.io.ByteArrayOutputStream

class LayoutClientAService(
    private val dados: FaturaPdfDto
) : ILayout {
    override fun buildLayout(): ByteArray {
        val templateStream = javaClass.getResourceAsStream("/reports/fatura_client_a.jrxml")
        val jasperReport = JasperCompileManager.compileReport(templateStream)

        val parameters = HashMap<String, Any>()
        val fatura = dados.faturaDto
        val empresa = dados.empresa

        parameters["nomeEmpresa"] = empresa.nome
        parameters["cnpjEmpresa"] = empresa.cnpj
        parameters["emailEmpresa"] = empresa.email

        parameters["codigoLancamentoIntegracao"] = fatura.codigoLancamentoIntegracao
        parameters["codigoCliente"] = fatura.codigoCliente
        parameters["dataVencimento"] = fatura.dataVencimento
        parameters["valor"] = fatura.valor
        parameters["codigoCategoria"] = fatura.codigoCategoria
        parameters["dataPrevisao"] = fatura.dataPrevisao
        parameters["idContaCorrente"] = fatura.idContaCorrente

        parameters["descricao"] = dados.descricao


        val jasperPrint  = JasperFillManager.fillReport(
            jasperReport,
            parameters,
            JREmptyDataSource()
        )
        val outputStream = ByteArrayOutputStream()

        JasperExportManager.exportReportToPdfStream(
            jasperPrint,
            outputStream
        )

        return outputStream.toByteArray()
    }
}
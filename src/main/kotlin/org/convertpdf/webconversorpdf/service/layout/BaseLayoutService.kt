package org.convertpdf.webconversorpdf.service.layout

import net.sf.jasperreports.engine.JREmptyDataSource
import net.sf.jasperreports.engine.JasperCompileManager
import net.sf.jasperreports.engine.JasperExportManager
import net.sf.jasperreports.engine.JasperFillManager
import net.sf.jasperreports.engine.JasperReport
import org.convertpdf.webconversorpdf.dto.FaturaPdfDto
import java.io.ByteArrayOutputStream
import java.util.concurrent.ConcurrentHashMap

abstract class BaseLayoutService(
    private val dados: FaturaPdfDto,
    private val templatePath: String
) : ILayout {

    companion object {
        private val cache = ConcurrentHashMap<String, JasperReport>()
    }

    override fun buildLayout(): ByteArray {
        val jasperReport = cache.getOrPut(templatePath) {
            val stream = javaClass.getResourceAsStream(templatePath)
                ?: throw RuntimeException("Template não encontrado: $templatePath")
            JasperCompileManager.compileReport(stream)
        }

        val jasperPrint = JasperFillManager.fillReport(
            jasperReport,
            buildParameters(),
            JREmptyDataSource()
        )

        val outputStream = ByteArrayOutputStream()
        JasperExportManager.exportReportToPdfStream(jasperPrint, outputStream)
        return outputStream.toByteArray()
    }

    protected open fun buildParameters(): HashMap<String, Any> {
        val fatura = dados.faturaDto
        val empresa = dados.empresa

        return hashMapOf(
            "nomeEmpresa"                to empresa.nome,
            "cnpjEmpresa"                to empresa.cnpj,
            "emailEmpresa"               to empresa.email,
            "codigoLancamentoIntegracao" to fatura.codigoLancamentoIntegracao,
            "codigoCliente"              to fatura.codigoCliente,
            "dataVencimento"             to fatura.dataVencimento,
            "valor"                      to fatura.valor,
            "codigoCategoria"            to fatura.codigoCategoria,
            "dataPrevisao"               to fatura.dataPrevisao,
            "idContaCorrente"            to fatura.idContaCorrente,
            "descricao"                  to dados.descricao
        )
    }
}
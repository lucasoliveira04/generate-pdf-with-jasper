package org.convertpdf.webconversorpdf.service.layout

import net.sf.jasperreports.engine.JREmptyDataSource
import net.sf.jasperreports.engine.JasperCompileManager
import net.sf.jasperreports.engine.JasperExportManager
import net.sf.jasperreports.engine.JasperFillManager
import org.convertpdf.webconversorpdf.dto.FaturaPdfDto
import java.io.ByteArrayOutputStream

class LayoutClientBService(
    private val dados: FaturaPdfDto
) : ILayout {
    override fun buildLayout(): ByteArray {
        val templateStream = javaClass.getResourceAsStream("/reports/fatura_client_bv.jrxml")
        val jasperReport = JasperCompileManager.compileReport(templateStream)

        val parameters = HashMap<String, Any>()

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
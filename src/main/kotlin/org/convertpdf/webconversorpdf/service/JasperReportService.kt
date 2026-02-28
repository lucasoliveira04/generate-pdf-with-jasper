package org.convertpdf.webconversorpdf.service

import net.sf.jasperreports.engine.JREmptyDataSource
import net.sf.jasperreports.engine.JasperCompileManager
import net.sf.jasperreports.engine.JasperExportManager
import net.sf.jasperreports.engine.JasperFillManager
import org.springframework.core.io.ClassPathResource
import org.springframework.stereotype.Service

@Service
class JasperReportService {

    fun gerarRelatorio(): ByteArray {

        val resource = ClassPathResource("reports/relatorio_simples.jrxml")
        val inputStream = resource.inputStream

        val jasperReport = JasperCompileManager.compileReport(inputStream)

        val parametros = mutableMapOf<String, Any>() // ✅ agora é mutável

        val jasperPrint = JasperFillManager.fillReport(
            jasperReport,
            parametros,
            JREmptyDataSource()
        )

        return JasperExportManager.exportReportToPdf(jasperPrint)
    }
}
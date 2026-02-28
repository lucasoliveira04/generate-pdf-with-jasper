package org.convertpdf.webconversorpdf.controller

import org.convertpdf.webconversorpdf.service.JasperReportService
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class JasperController(private val jasperReportService: JasperReportService) {

    @GetMapping("/gerar-pdf")
    fun gerarPdf(): ResponseEntity<ByteArray> {
        val pdfBytes = jasperReportService.gerarRelatorio()

        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=relatorio.pdf")
            .contentType(MediaType.APPLICATION_PDF)
            .body(pdfBytes)
    }
}
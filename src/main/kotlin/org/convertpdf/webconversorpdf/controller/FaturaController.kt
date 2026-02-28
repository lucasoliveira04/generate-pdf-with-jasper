package org.convertpdf.webconversorpdf.controller

import org.convertpdf.webconversorpdf.dto.FaturaDto
import org.convertpdf.webconversorpdf.dto.FaturaGeradaPdfDto
import org.convertpdf.webconversorpdf.service.GerarFaturaService
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/faturas")
class FaturaController(
    private val gerarFaturaService: GerarFaturaService
) {

    @PostMapping("/gerar")
    fun gerar(@RequestBody dto: FaturaGeradaPdfDto): ResponseEntity<ByteArray> {

        val pdf = gerarFaturaService.gerar(dto)

        return ResponseEntity
            .ok()
            .header("Content-Disposition", "attachment; filename=fatura.pdf")
            .contentType(MediaType.APPLICATION_PDF)
            .body(pdf)
    }
}
package org.convertpdf.webconversorpdf.controller

import org.convertpdf.webconversorpdf.service.GerarFaturaService
import org.convertpdf.webconversorpdf.service.adapter.AdapterFaturaGeradaToPdf
import org.convertpdf.webconversorpdf.service.amqp.FaturaStore
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseBody

@Controller
@RequestMapping("/faturas")
class BusinessFaturaController(
    private val store: FaturaStore,
    private val buildFaturaPdf: GerarFaturaService,
) {

    @GetMapping("/business")
    fun visualizar(model: Model): String {
        return "view_fatura_amqp"
    }

    @GetMapping("/api")
    @ResponseBody
    fun listarFaturasApi(): Any {
        return store.listar()
    }

    @GetMapping("/gerar/{id}")
    fun gerarFatura(
        @PathVariable id: String
    ): ResponseEntity<ByteArray> {

        val mensagem = store.removerPorId(id)
            ?: throw IllegalStateException("Fatura não encontrada.")

        val adaptFatura = AdapterFaturaGeradaToPdf.adapta(
            mensagem.fatura,
            "Descrição exemplo"
        )

        val pdfBytes = buildFaturaPdf.gerarFatura(adaptFatura)

        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=${mensagem.fatura.id}.pdf")
            .contentType(MediaType.APPLICATION_PDF)
            .body(pdfBytes)
    }

    @DeleteMapping("/remover/{id}")
    @ResponseBody
    fun removerFatura(@PathVariable id: String): ResponseEntity<Void> {
        store.removerPorId(id)
            ?: return ResponseEntity.notFound().build()
        return ResponseEntity.notFound().build()
    }
}
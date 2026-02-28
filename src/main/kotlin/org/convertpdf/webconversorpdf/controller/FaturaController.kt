package org.convertpdf.webconversorpdf.controller

import org.convertpdf.webconversorpdf.listener.ListennerQueueService
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping

@Controller
class FaturaController(private val faturaService: ListennerQueueService) {

    @GetMapping("/processar-fatura")
    fun processarFila(model: Model): String {

        val mensagens = faturaService.exibirMensagensDaFila()

        model.addAttribute("faturas", mensagens)

        return "faturas"
    }
}
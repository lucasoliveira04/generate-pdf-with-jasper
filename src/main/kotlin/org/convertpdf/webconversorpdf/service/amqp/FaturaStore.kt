package org.convertpdf.webconversorpdf.service.amqp

import org.convertpdf.webconversorpdf.dto.GerarFaturaMessageDto
import org.springframework.stereotype.Service
import java.util.concurrent.CopyOnWriteArrayList

@Service
class FaturaStore {

    private val faturas = CopyOnWriteArrayList<GerarFaturaMessageDto>()

    fun adicionar(dto: GerarFaturaMessageDto) {
        faturas.add(dto)
    }

    fun listar(): List<GerarFaturaMessageDto> = faturas

    fun buscarPorId(id: String): GerarFaturaMessageDto? =
        faturas.firstOrNull { it.fatura.id == id }

    fun removerPorId(id: String): GerarFaturaMessageDto? {
        val fatura = faturas.find { it.fatura.id == id }
        if (fatura != null) {
            faturas.remove(fatura)
        }
        return fatura
    }
}
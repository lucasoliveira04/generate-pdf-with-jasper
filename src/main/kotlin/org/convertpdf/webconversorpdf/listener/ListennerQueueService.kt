package org.convertpdf.webconversorpdf.listener

import org.convertpdf.webconversorpdf.config.AmqpConfig
import org.convertpdf.webconversorpdf.dto.GerarFaturaMessageDto
import org.springframework.amqp.core.Message
import org.springframework.amqp.rabbit.core.RabbitTemplate
import org.springframework.stereotype.Service
import tools.jackson.databind.ObjectMapper

@Service
class ListennerQueueService(
    private val rabbitTemplate: RabbitTemplate
) {

    private val fila = AmqpConfig.BOWE_DEV_GERAR_FATURA
    private val objectMapper = ObjectMapper()

    fun exibirMensagensDaFila(): List<GerarFaturaMessageDto> {

        val mensagens = mutableListOf<GerarFaturaMessageDto>()

        var message = rabbitTemplate.receive(fila)

        while (message != null) {

            val bodyString = String(message.body)

            val dto = objectMapper.readValue(
                bodyString,
                GerarFaturaMessageDto::class.java
            )

            mensagens.add(dto)

            message = rabbitTemplate.receive(fila)

            println("Faturas no lote: ${dto.fatura}")
        }

        return mensagens
    }
}
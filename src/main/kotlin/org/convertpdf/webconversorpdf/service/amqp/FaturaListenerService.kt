package org.convertpdf.webconversorpdf.service.amqp

import com.fasterxml.jackson.databind.ObjectMapper
import com.rabbitmq.client.Channel
import org.convertpdf.webconversorpdf.dto.GerarFaturaMessageDto
import org.springframework.amqp.core.Message
import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.stereotype.Service

@Service
class FaturaListener(
    private val store: FaturaStore,
    private val objectMapper: tools.jackson.databind.ObjectMapper
) {

    @RabbitListener(queues = ["bowe-dev-gerar-fatura"])
    fun consumir(message: Message, channel: Channel) {

        try {
            val body = String(message.body)

            val dto = objectMapper.readValue(
                body,
                GerarFaturaMessageDto::class.java
            )

            println("Fatura recebida: ${dto.fatura.id} - ${dto.fatura.valor} - key ${dto.fatura.keyFatura}")

            store.adicionar(dto)

            channel.basicAck(
                message.messageProperties.deliveryTag,
                false
            )

        } catch (ex: Exception) {

            channel.basicNack(
                message.messageProperties.deliveryTag,
                false,
                true
            )
        }
    }
}
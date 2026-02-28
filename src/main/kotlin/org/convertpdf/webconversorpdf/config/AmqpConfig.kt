package org.convertpdf.webconversorpdf.config

import org.springframework.amqp.core.Queue
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class AmqpConfig {

    companion object {
        const val BOWE_DEV_GERAR_FATURA = "bowe-dev-gerar-fatura"
    }

    @Bean
    fun queue() = Queue(BOWE_DEV_GERAR_FATURA, true)
}
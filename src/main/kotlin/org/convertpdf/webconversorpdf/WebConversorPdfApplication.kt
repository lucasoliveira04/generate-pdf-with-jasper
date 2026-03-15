package org.convertpdf.webconversorpdf

import org.springframework.amqp.rabbit.annotation.EnableRabbit
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
@EnableRabbit
class WebConversorPdfApplication

fun main(args: Array<String>) {
    runApplication<WebConversorPdfApplication>(*args)
}

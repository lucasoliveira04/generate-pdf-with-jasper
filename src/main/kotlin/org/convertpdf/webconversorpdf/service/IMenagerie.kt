package org.convertpdf.webconversorpdf.service

interface IMenagerie {
    fun consumer(queueName: String, callback: (String) -> Unit)
}
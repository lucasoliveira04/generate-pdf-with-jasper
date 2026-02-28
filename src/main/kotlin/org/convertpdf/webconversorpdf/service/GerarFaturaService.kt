package org.convertpdf.webconversorpdf.service

import org.convertpdf.webconversorpdf.dto.DadosLayout
import org.convertpdf.webconversorpdf.dto.FaturaGeradaPdfDto
import org.convertpdf.webconversorpdf.service.factory.FaturaLayoutFactory
import org.springframework.stereotype.Service
import java.text.NumberFormat
import java.util.*


@Service
class GerarFaturaService {

    fun gerar(dto: FaturaGeradaPdfDto): ByteArray {
        val dadosLayout = FaturaLayoutAdapter.adapt(dto)
        val builder = FaturaLayoutFactory.create(dadosLayout)
        return builder.build()

    }

}
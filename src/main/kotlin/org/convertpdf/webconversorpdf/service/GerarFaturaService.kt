package org.convertpdf.webconversorpdf.service

import org.convertpdf.webconversorpdf.dto.FaturaGeradaPdfDto
import org.convertpdf.webconversorpdf.service.factory.FaturaLayoutFactory
import org.springframework.stereotype.Service


@Service
class GerarFaturaService {

    fun gerar(dto: FaturaGeradaPdfDto, layout: String): ByteArray {
        val dadosLayout = FaturaLayoutAdapter.adapt(dto, layout)
        val builder = FaturaLayoutFactory.create(dadosLayout, layout)
        return builder.build()
    }

}
package org.convertpdf.webconversorpdf.service

import org.convertpdf.webconversorpdf.dto.FaturaPdfDto
import org.springframework.stereotype.Service

@Service
class GerarFaturaService(
    private val layoutFactory: LayoutFactory
) {
    fun gerarFatura(dados: FaturaPdfDto, tipoLayout: String): ByteArray {
        val layout = layoutFactory.gerarLayout(dados, tipoLayout)
        return layout.buildLayout()
    }
}
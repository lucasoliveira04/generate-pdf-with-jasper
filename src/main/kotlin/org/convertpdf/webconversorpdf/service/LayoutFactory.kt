package org.convertpdf.webconversorpdf.service

import org.convertpdf.webconversorpdf.dto.FaturaPdfDto
import org.convertpdf.webconversorpdf.service.layout.ILayout
import org.convertpdf.webconversorpdf.service.layout.LayoutClientAService
import org.convertpdf.webconversorpdf.service.layout.LayoutClientBService
import org.convertpdf.webconversorpdf.service.layout.LayoutDefaultService
import org.springframework.stereotype.Service

@Service
class LayoutFactory {
    fun gerarLayout(dados: FaturaPdfDto, layoutUsed: String) : ILayout {
        return when (layoutUsed) {
           "default" -> LayoutDefaultService(dados)
            "clientea" -> LayoutClientAService(dados)
            "clienteb" -> LayoutClientBService(dados)
            else -> LayoutDefaultService(dados)
        }
    }
}
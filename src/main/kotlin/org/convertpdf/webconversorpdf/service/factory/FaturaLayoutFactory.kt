package org.convertpdf.webconversorpdf.service.factory

import org.convertpdf.webconversorpdf.dto.DadosLayout
import org.convertpdf.webconversorpdf.service.FaturaLayoutBuilder
import org.convertpdf.webconversorpdf.service.build.DefaultLayoutBuilder

object FaturaLayoutFactory {
    fun create(dados: DadosLayout): FaturaLayoutBuilder {
        return DefaultLayoutBuilder(dados)
    }
}
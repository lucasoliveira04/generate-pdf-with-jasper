package org.convertpdf.webconversorpdf.service.factory

import org.convertpdf.webconversorpdf.dto.DadosLayout
import org.convertpdf.webconversorpdf.service.FaturaLayoutBuilder
import org.convertpdf.webconversorpdf.service.build.DefaultLayoutBuilder
import org.convertpdf.webconversorpdf.service.build.FaturaClienteALayoutBuilder

object FaturaLayoutFactory {
    fun create(dados: DadosLayout, layout: String): FaturaLayoutBuilder {

        return when (layout) {

            "default" ->
                DefaultLayoutBuilder(dados)

            "clienta" ->
                FaturaClienteALayoutBuilder(dados)

            else ->
                DefaultLayoutBuilder(dados)
        }

    }
}
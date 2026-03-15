package org.convertpdf.webconversorpdf.service.layout

import org.convertpdf.webconversorpdf.dto.FaturaPdfDto

class LayoutDefaultService(
    private val dados: FaturaPdfDto
) : BaseLayoutService(dados, "/reports/fatura_default.jrxml") {
    override fun buildParameters(): HashMap<String, Any> {
        val base = super.buildParameters()

        base["codigoCliente"] = dados.faturaDto.codigoCliente.toString()
        base["valor"]           = dados.faturaDto.valor.toString()
        base["idContaCorrente"] = dados.faturaDto.idContaCorrente.toString()

        return base
    }
}
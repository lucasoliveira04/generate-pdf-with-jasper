package org.convertpdf.webconversorpdf.service.adapter

import org.convertpdf.webconversorpdf.dto.DadosDaEmpresaDto
import org.convertpdf.webconversorpdf.dto.FaturaDto
import org.convertpdf.webconversorpdf.dto.FaturaPdfDto

object AdapterFaturaGeradaToPdf {
    fun adapta(faturaDto: FaturaDto, descricao: String) : FaturaPdfDto {
        val empresa = DadosDaEmpresaDto(
            nome = "Empresa Exemplo LTDA",
            cnpj = "12.345.678/0001-90",
            email = "email@gmail.com"
        )

        return FaturaPdfDto(
            faturaDto = faturaDto,
            empresa = empresa,
            descricao = descricao
        )
    }
}
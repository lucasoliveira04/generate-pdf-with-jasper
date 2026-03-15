package org.convertpdf.webconversorpdf.dto

data class FaturaPdfDto(
    val faturaDto: FaturaDto,
    val empresa: DadosDaEmpresaDto,
    val descricao: String
)

data class DadosDaEmpresaDto(
    val nome: String,
    val cnpj: String,
    val email: String,
)

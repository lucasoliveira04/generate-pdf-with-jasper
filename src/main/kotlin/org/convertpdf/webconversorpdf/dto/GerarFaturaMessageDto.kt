package org.convertpdf.webconversorpdf.dto

data class GerarFaturaMessageDto(
    val fatura: FaturaDto,
    val response_omie: ResponseOmieDto
)

package org.convertpdf.webconversorpdf.dto

data class ResponseOmieDto(
    val http_status: Int,
    val headers: Map<String, String>,
    val raw_body: List<LoteDto>
)
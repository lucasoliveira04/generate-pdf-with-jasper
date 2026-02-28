package org.convertpdf.webconversorpdf.dto

data class LoteDto(
    val lote: Int,
    val codigo_status: String,
    val descricao_status: String,
    val status_lote: List<StatusLoteDto>
)

data class StatusLoteDto(
    val codigo_lancamento_integracao: String,
    val codigo_lancamento_omie: Long,
    val codigo_status: String,
    val descricao_status: String
)
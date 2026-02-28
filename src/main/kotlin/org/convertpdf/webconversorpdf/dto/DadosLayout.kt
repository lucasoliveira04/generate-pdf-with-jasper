package org.convertpdf.webconversorpdf.dto

data class DadosLayout(

    val layout: String,

    // FATURA
    val numeroFatura: String,
    val dataVencimento: String,
    val dataEmissao: String,
    val valorTotal: String,

    // CLIENTE
    val clienteNome: String,
    val clienteDocumento: String,
    val clienteEmail: String,
    val clienteTelefone: String,

    val clienteEndereco: String,
    val clienteCidadeEstado: String,
    val clienteCep: String,

    // EMPRESA
    val empresaNome: String,
    val empresaDocumento: String,
    val empresaEmail: String,
    val empresaTelefone: String,

    val empresaEndereco: String,
    val empresaCidadeEstado: String,
    val empresaCep: String,

    // PAGAMENTO
    val codigoBarras: String,
    val linhaDigitavel: String,
    val chavePix: String?,

    // INFORMAÇÕES
    val instrucoes: String,
    val observacoes: String,

    // ITENS
    val itens: List<ItemFaturaDto>
)
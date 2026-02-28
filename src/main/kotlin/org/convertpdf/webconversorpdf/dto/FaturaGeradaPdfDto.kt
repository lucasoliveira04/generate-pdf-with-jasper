package org.convertpdf.webconversorpdf.dto

data class FaturaGeradaPdfDto(
    val fatura: FaturaDto,
    val cliente: ClienteDto,
    val enderecoCliente: EnderecoDto,
    val empresa: EmpresaDto,
    val pagamento: PagamentoDto,
    val itens: List<ItemFaturaDto>,
    val infoAdicional: InfoAdicionalDto
)

data class ClienteDto(
    val nome: String,
    val documento: String,
    val email: String,
    val telefone: String
)

data class EnderecoDto(
    val logradouro: String,
    val numero: String,
    val complemento: String?,
    val bairro: String,
    val cidade: String,
    val estado: String,
    val cep: String
)

data class EmpresaDto(
    val nome: String,
    val cnpj: String,
    val email: String,
    val telefone: String,
    val endereco: EnderecoDto
)

data class PagamentoDto(
    val codigoBarras: String,
    val linhaDigitavel: String,
    val qrCodePix: String?,
    val chavePix: String?,
    val banco: String?,
    val agencia: String?,
    val conta: String?
)

data class ItemFaturaDto(
    val descricao: String,
    val quantidade: Int,
    val valorUnitario: Double,
    val valorTotal: Double
)

data class InfoAdicionalDto(
    val instrucoesPagamento: String,
    val observacoes: String,
    val multaAtrasoPercentual: Double,
    val jurosDiaPercentual: Double
)
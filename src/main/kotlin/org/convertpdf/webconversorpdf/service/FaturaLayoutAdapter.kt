package org.convertpdf.webconversorpdf.service

import org.convertpdf.webconversorpdf.dto.DadosLayout
import org.convertpdf.webconversorpdf.dto.FaturaGeradaPdfDto

object FaturaLayoutAdapter {

    fun adapt(dto: FaturaGeradaPdfDto, layout: String): DadosLayout {

        val enderecoCliente = dto.enderecoCliente
        val enderecoEmpresa = dto.empresa.endereco

        return DadosLayout(
            layout = layout,
            numeroFatura = dto.fatura.id,

            dataEmissao = dto.fatura.dataPrevisao,

            dataVencimento = dto.fatura.dataVencimento,

            valorTotal = "R$ %.2f".format(dto.fatura.valor),

            clienteNome = dto.cliente.nome,
            clienteDocumento = dto.cliente.documento,
            clienteEmail = dto.cliente.email,
            clienteTelefone = dto.cliente.telefone,

            clienteEndereco =
                "${enderecoCliente.logradouro}, ${enderecoCliente.numero} ${enderecoCliente.complemento ?: ""}",

            clienteCidadeEstado =
                "${enderecoCliente.cidade} - ${enderecoCliente.estado}",

            clienteCep = enderecoCliente.cep,

            empresaNome = dto.empresa.nome,
            empresaDocumento = dto.empresa.cnpj,
            empresaEmail = dto.empresa.email,
            empresaTelefone = dto.empresa.telefone,

            empresaEndereco =
                "${enderecoEmpresa.logradouro}, ${enderecoEmpresa.numero}",

            empresaCidadeEstado =
                "${enderecoEmpresa.cidade} - ${enderecoEmpresa.estado}",

            empresaCep = enderecoEmpresa.cep,

            codigoBarras = dto.pagamento.codigoBarras,

            linhaDigitavel = dto.pagamento.linhaDigitavel,

            chavePix = dto.pagamento.chavePix,

            instrucoes = dto.infoAdicional.instrucoesPagamento,

            observacoes = dto.infoAdicional.observacoes,

            itens = dto.itens
        )
    }
}
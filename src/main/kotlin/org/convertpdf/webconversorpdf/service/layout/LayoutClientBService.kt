package org.convertpdf.webconversorpdf.service.layout

import org.convertpdf.webconversorpdf.dto.FaturaPdfDto

class LayoutClientBService(
    private val dados: FaturaPdfDto
) : BaseLayoutService(dados, "/reports/fatura_client_b.jrxml") {}
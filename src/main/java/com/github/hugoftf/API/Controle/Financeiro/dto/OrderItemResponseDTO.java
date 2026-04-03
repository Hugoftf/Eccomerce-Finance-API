package com.github.hugoftf.API.Controle.Financeiro.dto;

import java.math.BigDecimal;

public record OrderItemResponseDTO(
        String productName,
        Integer quantity,
        BigDecimal price
) {
}

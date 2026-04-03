package com.github.hugoftf.API.Controle.Financeiro.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record OrderResponseDTO(

        UUID id,
        LocalDateTime date,
        BigDecimal totalAmount,
        List<OrderItemResponseDTO> itens
) {
}

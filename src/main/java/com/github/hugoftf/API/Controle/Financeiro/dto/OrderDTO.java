package com.github.hugoftf.API.Controle.Financeiro.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.List;
import java.util.UUID;

public record OrderDTO(

        @NotEmpty
        List<OrderItemDTO> itens
) {
}

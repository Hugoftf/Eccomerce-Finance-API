package com.github.hugoftf.API.Controle.Financeiro.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.UUID;

public record OrderItemDTO(
        @NotNull
        UUID productId,

        @NotNull
                @Positive
        Integer quantity
) {
}

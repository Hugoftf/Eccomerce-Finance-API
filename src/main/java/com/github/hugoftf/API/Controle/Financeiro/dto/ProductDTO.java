package com.github.hugoftf.API.Controle.Financeiro.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record ProductDTO(
    @NotBlank
    String name,

    @NotNull
    @Positive
    BigDecimal price,

    @NotNull
    Integer stock
){
}

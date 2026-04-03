package com.github.hugoftf.API.Controle.Financeiro.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductResponseDTO(
        UUID id, String name, BigDecimal price) {
}

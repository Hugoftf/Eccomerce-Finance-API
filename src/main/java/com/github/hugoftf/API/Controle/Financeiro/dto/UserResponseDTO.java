package com.github.hugoftf.API.Controle.Financeiro.dto;

import java.util.UUID;

public record UserResponseDTO(
        UUID id,
        String name,
        String role
) {
}

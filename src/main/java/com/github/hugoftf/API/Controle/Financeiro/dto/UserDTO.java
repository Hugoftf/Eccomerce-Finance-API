package com.github.hugoftf.API.Controle.Financeiro.dto;

import com.github.hugoftf.API.Controle.Financeiro.model.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserDTO(
        @NotNull(message = "O nome é obrigatorio")
        @Size(min = 2, max = 20)
        String name,
        @NotNull(message = "O campo email é obrigatorio")
        @Email
        String email,
        @NotNull(message = "A senha deve ser digitada")
        String password){




}

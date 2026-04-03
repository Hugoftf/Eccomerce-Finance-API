package com.github.hugoftf.API.Controle.Financeiro.repository;


import com.github.hugoftf.API.Controle.Financeiro.model.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {


    Optional<User> findByEmail(String email);

    boolean existsByEmail(@NotNull(message = "O campo email é obrigatorio") @Email String email);
}

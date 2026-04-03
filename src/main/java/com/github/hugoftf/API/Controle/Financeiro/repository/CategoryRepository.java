package com.github.hugoftf.API.Controle.Financeiro.repository;

import com.github.hugoftf.API.Controle.Financeiro.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    Optional<Category> findByName(String name);

    boolean existsByName(String name);
}

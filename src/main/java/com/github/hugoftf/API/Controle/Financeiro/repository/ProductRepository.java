package com.github.hugoftf.API.Controle.Financeiro.repository;

import com.github.hugoftf.API.Controle.Financeiro.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {

    Page<Product> findAll(Pageable pageable);

    Optional<Product> findByName(String name);

    List<Product> findByNameContainingIgnoreCase(String name);
}

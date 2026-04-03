package com.github.hugoftf.API.Controle.Financeiro.repository;

import com.github.hugoftf.API.Controle.Financeiro.model.Category;
import com.github.hugoftf.API.Controle.Financeiro.model.Transaction;
import com.github.hugoftf.API.Controle.Financeiro.model.TransactionType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

public interface TransactionRepository extends JpaRepository<Transaction, UUID> {

    Optional<Transaction> findByDescriptionAndTransactionDate(String description, LocalDate transactionDate);

    Page<Transaction> findAllByTransactionType(TransactionType type, Pageable pageable);

    Page<Transaction> findAllByCategoryId(Long categoryId, Pageable pageable);

    Page<Transaction> findAllByTransactionDateBetween(LocalDate start, LocalDate end, Pageable pageable);
}

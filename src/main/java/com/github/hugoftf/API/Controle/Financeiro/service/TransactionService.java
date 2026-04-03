package com.github.hugoftf.API.Controle.Financeiro.service;

import com.github.hugoftf.API.Controle.Financeiro.dto.TransactionDTO;
import com.github.hugoftf.API.Controle.Financeiro.exceptions.NotAllowedException;
import com.github.hugoftf.API.Controle.Financeiro.exceptions.NotFoundException;
import com.github.hugoftf.API.Controle.Financeiro.model.Category;
import com.github.hugoftf.API.Controle.Financeiro.model.Transaction;
import com.github.hugoftf.API.Controle.Financeiro.model.TransactionType;
import com.github.hugoftf.API.Controle.Financeiro.repository.CategoryRepository;
import com.github.hugoftf.API.Controle.Financeiro.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;


@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final CategoryRepository categoryRepository;

    public TransactionService(TransactionRepository transactionRepository,
                              CategoryRepository categoryRepository) {
        this.transactionRepository = transactionRepository;
        this.categoryRepository = categoryRepository;
    }


    public Transaction create(TransactionDTO dto) {

        Transaction transaction = dto.mapperToEntity();

        Category category = categoryRepository.findById(dto.category())
                .orElseThrow(() -> new NotFoundException("Categoria não encontrada"));

        transaction.setCategory(category);

        if (transaction.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new NotAllowedException("Valor deve ser maior que zero");
        }

        Optional<Transaction> existente = transactionRepository
                .findByDescriptionAndTransactionDate(
                        transaction.getDescription(),
                        transaction.getTransactionDate()
                );

        if (existente.isPresent()) {
            throw new NotAllowedException("Transação já existe");
        }

        return transactionRepository.save(transaction);
    }

    public Transaction findById(UUID id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new NotAllowedException("Transação não encontrada"));
    }

    public Page<Transaction> findAll(Pageable pageable) {
        return transactionRepository.findAll(pageable);
    }

    public Page<Transaction> findByType(TransactionType type, Pageable pageable) {
        return transactionRepository.findAllByTransactionType(type, pageable);
    }

    public Page<Transaction> findByCategory(Long categoryId, Pageable pageable) {
        return transactionRepository.findAllByCategoryId(categoryId, pageable);
    }

    public void delete(UUID id) {
        Transaction transaction = findById(id);
        transactionRepository.delete(transaction);
    }
}

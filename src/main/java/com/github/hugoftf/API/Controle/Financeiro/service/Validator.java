package com.github.hugoftf.API.Controle.Financeiro.service;

import com.github.hugoftf.API.Controle.Financeiro.exceptions.DuplicadeExceptions;
import com.github.hugoftf.API.Controle.Financeiro.exceptions.NotAllowedException;
import com.github.hugoftf.API.Controle.Financeiro.exceptions.NotFoundException;
import com.github.hugoftf.API.Controle.Financeiro.model.Category;
import com.github.hugoftf.API.Controle.Financeiro.model.Transaction;
import com.github.hugoftf.API.Controle.Financeiro.repository.CategoryRepository;
import com.github.hugoftf.API.Controle.Financeiro.repository.TransactionRepository;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;
import java.util.stream.Stream;

@Component
public class Validator {

    private final CategoryRepository categoryRepository;
    private final TransactionRepository transactionRepository;

    public Validator(CategoryRepository categoryRepository, TransactionRepository transactionRepository) {
        this.categoryRepository = categoryRepository;
        this.transactionRepository = transactionRepository;
    }

    public void validateCategory(Category category) {
        Optional<Category> categoryEncontrado = categoryRepository.findByName(category.getName());

        if (categoryEncontrado.isPresent()) {
            Category existente = categoryEncontrado.get();


            if (category.getId() == null || !category.getId().equals(existente.getId())) {
                throw new DuplicadeExceptions("Categoria já existente");
            }
        }
    }

    public Category validateGetCategory(Long id){
        Optional<Category> encontrou = categoryRepository.findById(id);
        if (encontrou.isEmpty()){
            throw new NotFoundException("Categoria não encontrada");
        }
        return encontrou.get();
    }

    public Transaction validateGetTransaction(String id){
        UUID uuid = UUID.fromString(id);
        Optional<Transaction> byId = transactionRepository.findById(uuid);
        if (byId.isEmpty()){
            throw new NotFoundException("Categoria não encontrada");
        }
        return byId.get();
    }




    public void validadeTransaction(Transaction transaction){
        Optional<Transaction> transactionResultado  = transactionRepository.
                findByDescriptionAndTransactionDate(transaction.getDescription()
                , transaction.getTransactionDate());


        if (transactionResultado.isPresent()) {
            Transaction existente = transactionResultado.get();


            if (transaction.getId() == null || !transaction.getId().equals(existente.getId())) {
                throw new DuplicadeExceptions("Categoria já existente");
            }
        }
    }
}

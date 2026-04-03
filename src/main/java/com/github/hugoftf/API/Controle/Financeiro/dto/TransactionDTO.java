package com.github.hugoftf.API.Controle.Financeiro.dto;

import com.github.hugoftf.API.Controle.Financeiro.model.Category;
import com.github.hugoftf.API.Controle.Financeiro.model.Transaction;
import com.github.hugoftf.API.Controle.Financeiro.model.TransactionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.beans.Transient;
import java.math.BigDecimal;
import java.time.LocalDate;


public record TransactionDTO(

        @NotNull(message = "O id da Categoria é obrigatória")
        Long category,
        @NotBlank(message = "A descrição é obrigatória")
        @Size(min = 2, max = 100, message = "Tamanho maximo é de 100 caracteres")
        String description,
        @NotNull(message = "O montante é obrigatório")
        BigDecimal amount,
        @NotBlank(message = "O tipo de transação é obrigatorio")
        String transactionType
) {

        public Transaction mapperToEntity() {
                Transaction transaction = new Transaction();

                transaction.setTransactionDate(LocalDate.now());
                transaction.setTransactionType
                        (TransactionType.valueOf(this.transactionType.toUpperCase()));
                transaction.setDescription(this.description);
                transaction.setAmount(this.amount);

                return transaction;
        }
}
package com.github.hugoftf.API.Controle.Financeiro.model;

public enum TransactionType {

    INCOME("Receita"),
    EXPENSE("Despesa");

    private final String description;

    TransactionType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public static TransactionType fromString(String value) {
        return TransactionType.valueOf(value.toUpperCase());
    }

    public boolean isIncome() {
        return this == INCOME;
    }

    public boolean isExpense() {
        return this == EXPENSE;
    }
}

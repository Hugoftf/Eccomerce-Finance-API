package com.github.hugoftf.API.Controle.Financeiro.model;

public enum Role {

    USER("Usuário"),
    ADMIN("Administrador");

    private final String description;

    Role(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
package com.github.hugoftf.API.Controle.Financeiro.dto;

import com.github.hugoftf.API.Controle.Financeiro.model.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CategoryDTO(

        @NotBlank(message = "Campo obrigatorio")
        @Size(min = 2, max = 100, message = "Tamanho máximo não permitido")
        String name
) {

    public Category mapperToCategory(){
        Category category = new Category();
        category.setName(this.name);
        return category;
    }
}

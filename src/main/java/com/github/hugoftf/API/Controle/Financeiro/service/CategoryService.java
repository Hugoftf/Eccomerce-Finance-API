package com.github.hugoftf.API.Controle.Financeiro.service;

import com.github.hugoftf.API.Controle.Financeiro.dto.CategoryDTO;
import com.github.hugoftf.API.Controle.Financeiro.exceptions.DuplicadeExceptions;
import com.github.hugoftf.API.Controle.Financeiro.exceptions.NotFoundException;
import com.github.hugoftf.API.Controle.Financeiro.exceptions.ResourceNotFoundException;
import com.github.hugoftf.API.Controle.Financeiro.model.Category;
import com.github.hugoftf.API.Controle.Financeiro.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class CategoryService {


    public final CategoryRepository categoryRepository;



    public CategoryService(CategoryRepository categoryRepository, Validator validator) {
        this.categoryRepository = categoryRepository;

    }


    public Category save(Category category){
        if (categoryRepository.existsByName(category.getName())) {
            throw new DuplicadeExceptions("Categoria já existente");
        }

        return categoryRepository.save(category);
    }

    public Category getCategory(Long id){
        return categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Categoria não encontrada"));
    }

    public void deleteCategory(Long id){
        Optional<Category> byId = categoryRepository.findById(id);
        if (byId.isEmpty()){
         throw new NotFoundException("Categoria não encontrada");
        }
        categoryRepository.delete(byId.get());
    }

}

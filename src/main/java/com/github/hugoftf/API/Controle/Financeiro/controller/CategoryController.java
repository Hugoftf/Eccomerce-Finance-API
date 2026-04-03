package com.github.hugoftf.API.Controle.Financeiro.controller;


import com.github.hugoftf.API.Controle.Financeiro.dto.CategoryDTO;
import com.github.hugoftf.API.Controle.Financeiro.mapper.CategoryMapper;
import com.github.hugoftf.API.Controle.Financeiro.model.Category;
import com.github.hugoftf.API.Controle.Financeiro.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;

    public CategoryController(CategoryService categoryService,
                              CategoryMapper categoryMapper) {
        this.categoryService = categoryService;
        this.categoryMapper = categoryMapper;
    }

    @PostMapping
    //@PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CategoryDTO> create(@RequestBody @Valid CategoryDTO dto){

        Category category = categoryMapper.toEntity(dto);
        Category saved = categoryService.save(category);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();

        return ResponseEntity.created(uri)
                .body(categoryMapper.toDTO(saved));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryDTO> getById(@PathVariable Long id){

        Category category = categoryService.getCategory(id);
        return ResponseEntity.ok(categoryMapper.toDTO(category));
    }

    @PutMapping("/{id}")
    //@PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CategoryDTO> update(@PathVariable Long id,
                                              @RequestBody @Valid CategoryDTO dto){

        Category entity = categoryMapper.toEntity(dto);
        categoryService.save(entity);
        return ResponseEntity.ok(categoryMapper.toDTO(entity));
    }

    @DeleteMapping("/{id}")
    //@PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id){

        categoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }
}

package com.github.hugoftf.API.Controle.Financeiro.mapper;

import com.github.hugoftf.API.Controle.Financeiro.dto.CategoryDTO;
import com.github.hugoftf.API.Controle.Financeiro.model.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    Category toEntity(CategoryDTO dto);
    CategoryDTO toDTO(Category category);
}

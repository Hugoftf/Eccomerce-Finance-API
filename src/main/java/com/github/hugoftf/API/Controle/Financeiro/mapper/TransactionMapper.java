package com.github.hugoftf.API.Controle.Financeiro.mapper;

import com.github.hugoftf.API.Controle.Financeiro.dto.TransactionDTO;
import com.github.hugoftf.API.Controle.Financeiro.model.Category;
import com.github.hugoftf.API.Controle.Financeiro.model.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

    @Mapping(target = "category", source = "category", qualifiedByName = "mapCategory")
    Transaction toEntity(TransactionDTO transactionDTO);

    @Mapping(target = "category", source = "category", qualifiedByName = "mapCategoryToId")
    TransactionDTO toDTO(Transaction transaction);

    // Long → Category
    @Named("mapCategory")
    default Category mapCategory(Long id) {
        if (id == null) return null;

        Category category = new Category();
        category.setId(id);
        return category;
    }

    // Category → Long
    @Named("mapCategoryToId")
    default Long mapCategoryToId(Category category) {
        if (category == null) return null;
        return category.getId();
    }
}
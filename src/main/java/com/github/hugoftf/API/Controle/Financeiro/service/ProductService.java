package com.github.hugoftf.API.Controle.Financeiro.service;

import com.github.hugoftf.API.Controle.Financeiro.dto.ProductDTO;
import com.github.hugoftf.API.Controle.Financeiro.dto.ProductResponseDTO;
import com.github.hugoftf.API.Controle.Financeiro.exceptions.BusinessException;
import com.github.hugoftf.API.Controle.Financeiro.model.Product;
import com.github.hugoftf.API.Controle.Financeiro.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ProductResponseDTO create(ProductDTO dto) {

        validate(dto);

        Product product = new Product();
        product.setName(dto.name());
        product.setPrice(dto.price());
        product.setStockQuantity(dto.stock());

        Product saved = repository.save(product);

        return mapToResponse(saved);
    }

    public Page<ProductResponseDTO> list(Pageable pageable) {
        return repository.findAll(pageable)
                .map(this::mapToResponse);
    }

    public ProductResponseDTO findById(UUID id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new BusinessException("Produto não encontrado"));

        return mapToResponse(product);
    }

    @Transactional
    public ProductResponseDTO update(UUID id, ProductDTO dto) {

        validate(dto);

        Product product = repository.findById(id)
                .orElseThrow(() -> new BusinessException("Produto não encontrado"));

        product.setName(dto.name());
        product.setPrice(dto.price());
        product.setStockQuantity(dto.stock());

        return mapToResponse(repository.save(product));
    }

    @Transactional
    public void delete(UUID id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new BusinessException("Produto não encontrado"));

        repository.delete(product);
    }

    private void validate(ProductDTO dto) {
        if (dto.name() == null || dto.name().isBlank()) {
            throw new BusinessException("Nome é obrigatório");
        }

        if (dto.price().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Preço deve ser maior que zero");
        }

        if (dto.stock() < 0) {
            throw new BusinessException("Estoque não pode ser negativo");
        }
    }

    private ProductResponseDTO mapToResponse(Product product) {
        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getPrice()
        );
    }
}

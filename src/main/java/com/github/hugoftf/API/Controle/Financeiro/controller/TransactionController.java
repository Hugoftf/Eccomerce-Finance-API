package com.github.hugoftf.API.Controle.Financeiro.controller;


import com.github.hugoftf.API.Controle.Financeiro.dto.CategoryDTO;
import com.github.hugoftf.API.Controle.Financeiro.dto.TransactionDTO;
import com.github.hugoftf.API.Controle.Financeiro.mapper.TransactionMapper;
import com.github.hugoftf.API.Controle.Financeiro.model.Category;
import com.github.hugoftf.API.Controle.Financeiro.model.Transaction;
import com.github.hugoftf.API.Controle.Financeiro.model.TransactionType;
import com.github.hugoftf.API.Controle.Financeiro.repository.TransactionRepository;
import com.github.hugoftf.API.Controle.Financeiro.service.TransactionService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.LocalDate;
import java.util.UUID;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService service;
    private final TransactionMapper mapper;

    public TransactionController(TransactionService service,
                                 TransactionMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping
   // @PreAuthorize("hasRole('USER')")
    public ResponseEntity<TransactionDTO> create(@RequestBody @Valid TransactionDTO dto){

        Transaction saved = service.create(dto);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();

        return ResponseEntity.created(uri)
                .body(mapper.toDTO(saved));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<TransactionDTO> getById(@PathVariable UUID id){

        Transaction transaction = service.findById(id);

        return ResponseEntity.ok(mapper.toDTO(transaction));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<Void> delete(@PathVariable UUID id){

        service.delete(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<TransactionDTO> update(@PathVariable UUID id,
                                                 @RequestBody @Valid TransactionDTO dto){

        service.findById(id);
        Transaction transaction = service.create(dto);
        return ResponseEntity.ok(mapper.toDTO(transaction));
    }
}




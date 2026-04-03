package com.github.hugoftf.API.Controle.Financeiro.controller;

import com.github.hugoftf.API.Controle.Financeiro.dto.OrderDTO;
import com.github.hugoftf.API.Controle.Financeiro.dto.OrderResponseDTO;
import com.github.hugoftf.API.Controle.Financeiro.model.User;
import com.github.hugoftf.API.Controle.Financeiro.service.OrderService;
import com.github.hugoftf.API.Controle.Financeiro.service.UserService;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;
    private final UserService userService;

    public OrderController(OrderService service,
                           UserService userService) {
        this.service = service;
        this.userService = userService;
    }

    @PostMapping
    //@PreAuthorize("hasRole('USER')")
    public ResponseEntity<OrderResponseDTO> create(@RequestBody @Valid OrderDTO dto,
                                                   Authentication authentication) {

        String email = authentication.getName();
        User user = userService.findByEmail(email);

        OrderResponseDTO response = service.create(dto, user);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
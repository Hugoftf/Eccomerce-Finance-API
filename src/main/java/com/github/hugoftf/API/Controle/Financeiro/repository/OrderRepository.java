package com.github.hugoftf.API.Controle.Financeiro.repository;

import com.github.hugoftf.API.Controle.Financeiro.model.Order;
import com.github.hugoftf.API.Controle.Financeiro.model.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {

    Page<Order> findAllByUserId(UUID userId, Pageable pageable);

    Page<Order> findAllByStatus(OrderStatus status, Pageable pageable);
}

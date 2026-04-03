package com.github.hugoftf.API.Controle.Financeiro.repository;

import com.github.hugoftf.API.Controle.Financeiro.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface OrderItemRepository extends JpaRepository<OrderItem, UUID> {

    List<OrderItem> findByOrderId(UUID orderId);
}

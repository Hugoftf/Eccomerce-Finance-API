
package com.github.hugoftf.API.Controle.Financeiro.service;

import com.github.hugoftf.API.Controle.Financeiro.dto.OrderDTO;

import com.github.hugoftf.API.Controle.Financeiro.dto.OrderItemDTO;
import com.github.hugoftf.API.Controle.Financeiro.dto.OrderItemResponseDTO;
import com.github.hugoftf.API.Controle.Financeiro.dto.OrderResponseDTO;
import com.github.hugoftf.API.Controle.Financeiro.exceptions.BusinessException;
import com.github.hugoftf.API.Controle.Financeiro.model.*;
import com.github.hugoftf.API.Controle.Financeiro.repository.OrderItemRepository;
import com.github.hugoftf.API.Controle.Financeiro.repository.OrderRepository;
import com.github.hugoftf.API.Controle.Financeiro.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;



import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final OrderItemRepository orderItemRepository;

    public OrderService(OrderRepository orderRepository,
                        ProductRepository productRepository,
                        OrderItemRepository orderItemRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.orderItemRepository = orderItemRepository;
    }

    @Transactional
    public OrderResponseDTO create(OrderDTO dto, User user) {

        if (dto.itens() == null || dto.itens().isEmpty()) {
            throw new BusinessException("Pedido precisa ter itens");
        }

        Order order = new Order();
        order.setUser(user);
        order.setDate(LocalDateTime.now());
        order.setStatus(OrderStatus.CREATED);

        BigDecimal total = BigDecimal.ZERO;
        List<OrderItem> items = new ArrayList<>();

        for (OrderItemDTO itemDTO : dto.itens()) {

            Product product = productRepository.findById(itemDTO.productId())
                    .orElseThrow(() -> new BusinessException("Produto não encontrado"));

            if (product.getStockQuantity() < itemDTO.quantity()) {
                throw new BusinessException("Estoque insuficiente para: " + product.getName());
            }


            product.setStockQuantity(product.getStockQuantity() - itemDTO.quantity());
            productRepository.save(product);

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(itemDTO.quantity());
            item.setPrice(product.getPrice());

            total = total.add(product.getPrice()
                    .multiply(BigDecimal.valueOf(itemDTO.quantity())));

            items.add(item);
        }

        order.setTotalAmount(total);
        order.setItems(items);

        Order savedOrder = orderRepository.save(order);

        return mapToResponse(savedOrder);
    }

    private OrderResponseDTO mapToResponse(Order order) {

        List<OrderItemResponseDTO> itemDTOs = order.getItems().stream()
                .map(item -> new OrderItemResponseDTO(
                        item.getProduct().getName(),
                        item.getQuantity(),
                        item.getPrice()
                ))
                .toList();

        return new OrderResponseDTO(
                order.getId(),
                order.getDate(),
                order.getTotalAmount(),
                itemDTOs
        );
    }
}
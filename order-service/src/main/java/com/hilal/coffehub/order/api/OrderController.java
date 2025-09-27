/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hilal.coffehub.order.api;

import com.hilal.coffehub.order.domain.Order;
import com.hilal.coffehub.order.dto.CreateOrderRequest;
import com.hilal.coffehub.order.repo.OrderRepository;
import com.hilal.coffehub.order.service.OrderService;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author hilal
 */
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService svc;
    private final OrderRepository repo;

    @PostMapping
    public Order create(@RequestBody CreateOrderRequest req) {
        return svc.createOrder(req);
    }

    @GetMapping("/{id}")
    public Optional<Order> get(@PathVariable UUID id) {
        return repo.findById(id);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hilal.coffehub.order.service;

import com.hilal.coffehub.order.domain.Customer;
import com.hilal.coffehub.order.domain.Order;
import com.hilal.coffehub.order.domain.OrderItem;
import com.hilal.coffehub.order.dto.CreateOrderRequest;
import com.hilal.coffehub.order.repo.CustomerRepository;
import com.hilal.coffehub.order.repo.OrderItemRepository;
import com.hilal.coffehub.order.repo.OrderRepository;
import jakarta.transaction.Transactional;
import java.time.Clock;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *
 * @author hilal
 */
@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepo;
    private final OrderItemRepository itemRepo;
    private final CustomerRepository custRepo;
    private final Clock clock;

    @Transactional
    public Order createOrder(CreateOrderRequest req) {
        Customer c = custRepo.findById(req.customerId()).orElseThrow();
        Order o = new Order();
        o.setCustomer(c);
        o.setOrderDate(LocalDate.now(clock));
        o.setStatus("NEW");

        long total = 0L;
        Order saved = orderRepo.save(o);
        for (var it : req.items()) {
            OrderItem oi = new OrderItem();
            oi.setOrder(saved);
            oi.setProductId(it.productId());
            oi.setQty(it.qty());
            oi.setPriceCents(it.priceCents());
            total += (long) it.qty() * it.priceCents();
            itemRepo.save(oi);
        }
        saved.setTotalCents(total);
        return orderRepo.save(saved);
    }
}

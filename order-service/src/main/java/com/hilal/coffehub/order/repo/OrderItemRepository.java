/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.hilal.coffehub.order.repo;

import com.hilal.coffehub.order.domain.OrderItem;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author hilal
 */
public interface OrderItemRepository extends JpaRepository<OrderItem, UUID> {
}

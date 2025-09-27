/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.hilal.coffehub.order.repo;

import com.hilal.coffehub.order.domain.Customer;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author hilal
 */
public interface CustomerRepository extends JpaRepository<Customer, UUID> {
}

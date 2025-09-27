/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hilal.coffehub.order.dto;

import java.util.UUID;

/**
 *
 * @author hilal
 */
public record CreateOrderRequest(UUID customerId, java.util.List<Item> items) {

    public record Item(UUID productId, int qty, long priceCents) {

    }
}

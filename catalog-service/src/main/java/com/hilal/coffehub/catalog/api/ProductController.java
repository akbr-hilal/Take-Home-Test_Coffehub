/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hilal.coffehub.catalog.api;

import com.hilal.coffehub.catalog.domain.Product;
import com.hilal.coffehub.catalog.service.ProductService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author hilal
 */
record CreateProductReq(String name, long priceCents, Boolean active, UUID categoryId) {

};

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService svc;

    @GetMapping
    public List<Product> list(@RequestParam(defaultValue = "true") boolean active) {
        return svc.listActive();
    }

    @PostMapping
    public Product create(@RequestBody CreateProductReq req) {
        Product p = new Product();
        p.setName(req.name());
        p.setPriceCents(req.priceCents());
        p.setIsActive(req.active() == null ? true : req.active());
        return svc.save(p, req.categoryId());
    }
}

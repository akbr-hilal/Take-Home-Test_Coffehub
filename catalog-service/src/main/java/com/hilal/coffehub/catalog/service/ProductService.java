/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hilal.coffehub.catalog.service;


import com.hilal.coffehub.catalog.domain.Product;
import com.hilal.coffehub.catalog.repo.CategoryRepository;
import com.hilal.coffehub.catalog.repo.ProductRepository;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *
 * @author hilal
 */
@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repo;
    private final CategoryRepository categoryRepo;

    public Product save(Product p, UUID categoryId) {
        p.setCategory(categoryRepo.findById(categoryId).orElseThrow());
        return repo.save(p);
    }

    public List<Product> listActive() {
        return repo.findByIsActiveTrue();
    }
}

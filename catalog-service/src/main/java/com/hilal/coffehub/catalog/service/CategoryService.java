/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hilal.coffehub.catalog.service;

import com.hilal.coffehub.catalog.domain.Category;
import com.hilal.coffehub.catalog.repo.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *
 * @author hilal
 */
@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository repo;

    public Category save(Category c) {
        return repo.save(c);
    }
}

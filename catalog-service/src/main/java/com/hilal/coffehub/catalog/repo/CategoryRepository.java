/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hilal.coffehub.catalog.repo;

import com.hilal.coffehub.catalog.domain.Category;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author hilal
 */
public interface CategoryRepository extends JpaRepository<Category, UUID> {}

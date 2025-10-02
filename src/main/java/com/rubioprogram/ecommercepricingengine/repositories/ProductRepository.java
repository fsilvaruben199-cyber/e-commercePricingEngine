package com.rubioprogram.ecommercepricingengine.repositories;

import com.rubioprogram.ecommercepricingengine.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
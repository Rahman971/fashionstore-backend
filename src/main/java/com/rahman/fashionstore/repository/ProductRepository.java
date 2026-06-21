package com.rahman.fashionstore.repository;

import com.rahman.fashionstore.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}
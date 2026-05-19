package com.example.ex3ss5.repository;

import com.example.ex3ss5.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}

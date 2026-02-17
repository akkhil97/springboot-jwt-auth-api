package com.akkhil97.jwtapi.repository;
import com.akkhil97.jwtapi.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
        extends JpaRepository<Product, Long> {}
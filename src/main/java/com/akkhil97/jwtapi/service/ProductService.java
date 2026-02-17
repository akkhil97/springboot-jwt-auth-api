package com.akkhil97.jwtapi.service;


import com.akkhil97.jwtapi.entity.Product;
import com.akkhil97.jwtapi.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepository repo;

    public Product create(Product p){
        return repo.save(p);
    }

    public List<Product> getAll(){
        return repo.findAll();
    }
}
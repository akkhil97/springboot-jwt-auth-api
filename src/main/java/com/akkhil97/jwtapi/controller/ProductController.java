package com.akkhil97.jwtapi.controller;

import com.akkhil97.jwtapi.entity.Product;
import com.akkhil97.jwtapi.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    ProductService service;

    @PostMapping
    public Product create(@RequestBody Product p){
        return service.create(p);
    }

    @GetMapping
    public List<Product> all(){
        return service.getAll();
    }
}
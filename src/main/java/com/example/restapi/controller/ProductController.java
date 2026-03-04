package com.example.restapi.controller;

import com.example.restapi.entity.Product;
import com.example.restapi.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository repository;

    // Get All Products
    @GetMapping
    public List<Product> getAllProducts() {
        return repository.getAllProducts();
    }

    // Get Product By ID
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable int id) {
        return repository.getProductById(id);
    }

    // Add Product
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return repository.addProduct(product);
    }

    // Update Product
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable int id,
                                 @RequestBody Product product) {
        return repository.updateProduct(id, product);
    }

    // Delete Product
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id) {
        return repository.deleteProduct(id);
    }
}
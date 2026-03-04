package com.example.restapi.repository;

import com.example.restapi.entity.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductRepository {

    private List<Product> productList = new ArrayList<>();

    public ProductRepository() {
        // Initial data
        productList.add(new Product(1, "Laptop"));
        productList.add(new Product(2, "Mobile"));
    }

    // Get All Products
    public List<Product> getAllProducts() {
        return productList;
    }

    // Get Product By ID
    public Product getProductById(int id) {
        return productList.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // Add Product
    public Product addProduct(Product product) {
        productList.add(product);
        return product;
    }

    // Update Product
    public Product updateProduct(int id, Product product) {
        for (Product p : productList) {
            if (p.getId() == id) {
                p.setName(product.getName());
                return p;
            }
        }
        return null;
    }

    // Delete Product
    public String deleteProduct(int id) {
        productList.removeIf(p -> p.getId() == id);
        return "Product Deleted Successfully";
    }
}

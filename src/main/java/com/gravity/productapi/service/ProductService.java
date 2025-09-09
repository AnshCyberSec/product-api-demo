package com.gravity.productapi.service;

import com.gravity.productapi.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private List<Product> products = new ArrayList<>();

    // Add product
    public Product addProduct(Product product) {
        products.add(product);
        return product;
    }

    // Get all products
    public List<Product> getAllProducts() {
        return products;
    }

    // Get product by ID
    public Optional<Product> getProductById(int id) {
        return products.stream().filter(p -> p.getId() == id).findFirst();
    }

    // Update product
    public Product updateProduct(int id, Product updatedProduct) {
        Optional<Product> existing = getProductById(id);
        if (existing.isPresent()) {
            Product p = existing.get();
            p.setName(updatedProduct.getName());
            p.setPrice(updatedProduct.getPrice());
            return p;
        }
        return null; // Not found
    }

    // Delete product
    public boolean deleteProduct(int id) {
        return products.removeIf(p -> p.getId() == id);
    }
}

package com.example.productmanagement.service;

import com.example.productmanagement.model.ProductModel;
import com.example.productmanagement.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Create
    public ProductModel addProduct(ProductModel product) {
        return repository.save(product);
    }

    // Read
    public List<ProductModel> getProducts() {
        return repository.findAll();
    }

    // Update
    public ProductModel updateProduct(String id, ProductModel product) {
        ProductModel existingProduct = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No Product found"));

        existingProduct.setName(product.getName());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setQuantity(product.getQuantity());
        existingProduct.setDescription(product.getDescription());

        return repository.save(existingProduct);
    }

    // Delete
    public ProductModel deleteById(String id) {
        ProductModel existingProduct = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No Product found"));

        repository.deleteById(id);
        return existingProduct;
    }
}
package com.example.productmanagement.controller;

import com.example.productmanagement.model.ProductModel;
import com.example.productmanagement.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // Create product
    @PostMapping
    public ProductModel addProduct(@RequestBody ProductModel product) {
        return service.addProduct(product);
    }

    // Get all products
    @GetMapping
    public List<ProductModel> getProducts() {
        return service.getProducts();
    }

    // Update product
    @PutMapping("/{id}")
    public ProductModel updateProduct(
            @PathVariable String id,
            @RequestBody ProductModel product) {
        return service.updateProduct(id, product);
    }

    // Delete product
    @DeleteMapping("/{id}")
    public ProductModel deleteById(@PathVariable String id) {
        return service.deleteById(id);
    }
}
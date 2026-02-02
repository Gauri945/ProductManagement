package com.example.productmanagement.repository;

import com.example.productmanagement.model.ProductModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository
        extends MongoRepository<ProductModel, String> {
}

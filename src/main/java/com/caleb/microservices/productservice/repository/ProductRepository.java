package com.caleb.microservices.productservice.repository;

import com.caleb.microservices.productservice.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository <Product,String> {
}

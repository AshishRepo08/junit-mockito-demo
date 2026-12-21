package com.example.testingDemo.service;

import com.example.testingDemo.customException.ProductNotFoundException;
import com.example.testingDemo.entity.Product;
import com.example.testingDemo.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException("Product not found: " + id));
    }

    public Product createProduct(Product product) {
        boolean alreadyExists = productRepository.existsByName(product.getName());

        if (alreadyExists) throw new IllegalArgumentException("Product already exists");

        return productRepository.save(product);
    }
}

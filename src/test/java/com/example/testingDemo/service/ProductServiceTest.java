package com.example.testingDemo.service;

import com.example.testingDemo.customException.ProductNotFoundException;
import com.example.testingDemo.entity.Product;
import com.example.testingDemo.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void shouldReturnProductWhenProductExists() {
        //Arrange
        Product product = new Product(1L, "Laptop", 10);

        Mockito.when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        //Act
        Product result = productService.getProductById(1L);

        //Assert
        assertEquals(1L, result.getId());
        assertEquals("Laptop", result.getName());

        Mockito.verify(productRepository).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenProductDoesNotExist() {
        // Arrange
        Mockito.when(productRepository.findById(99L)).thenReturn(Optional.empty());

        // Act
        ProductNotFoundException exception = assertThrows(ProductNotFoundException.class, () -> productService.getProductById(99L));

        // Assert
        assertEquals("Product not found: 99", exception.getMessage());

        Mockito.verify(productRepository).findById(99L);
    }

    @Test
    void shouldCreateProductWhenNameIsUnique() {
        // Arrange
        Product request = new Product(null, "Keyboard", 20);

        Product savedProduct = new Product(10L, "Keyboard", 20);

        Mockito.when(productRepository.existsByName("Keyboard")).thenReturn(false);
        Mockito.when(productRepository.save(request)).thenReturn(savedProduct);

        // Act
        Product result = productService.createProduct(request);

        // Assert
        assertEquals(10L, result.getId());
        assertEquals("Keyboard", result.getName());

        Mockito.verify(productRepository).existsByName("Keyboard");
        Mockito.verify(productRepository).save(request);
    }

    @Test
    void shouldRejectProductWhenNameAlreadyExists() {
        // Arrange
        Product request = new Product(null, "Keyboard", 20);

        Mockito.when(productRepository.existsByName("Keyboard")).thenReturn(true);

        // Act and Assert
        assertThrows(IllegalArgumentException.class, () -> productService.createProduct(request));

        Mockito.verify(productRepository).existsByName("Keyboard");
        Mockito.verify(productRepository, Mockito.never()).save(Mockito.any(Product.class));
    }

}
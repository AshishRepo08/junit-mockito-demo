package com.example.testingDemo.controller;

import com.example.testingDemo.entity.Product;
import com.example.testingDemo.service.ProductService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MockMvcBuilder;
import org.springframework.test.web.servlet.RequestBuilder;
import org.springframework.test.web.servlet.ResultMatcher;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    @Test
    @WithMockUser
    void shouldReturnProductWhenProductExists() throws Exception {
        // Arrange
        Product product = new Product(1L, "Laptop", 10);

        Mockito.when(productService.getProductById(1L)).thenReturn(product);

        // Act and Assert
        mockMvc
                .perform(MockMvcRequestBuilders.get("/api/products/1").accept(MediaType.APPLICATION_JSON))

                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(1))
                .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("Laptop"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.stock").value(10));

        Mockito.verify(productService).getProductById(1L);
    }

    @Test
    @WithMockUser
    void shouldCreateProductWhenRequestIsValid() throws Exception {

        // Arrange
        Product savedProduct = new Product(10L, "Keyboard", 20);
        Mockito.when(productService.createProduct(Mockito.any(Product.class))).thenReturn(savedProduct);

        String requestBody =
                """
                {
                    "name" : "Keyboard",
                    "stock" : 20
                }                
                """;

        // Act and Assert
        mockMvc.perform(
                MockMvcRequestBuilders
                        .post("/api/products")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody)
        )
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(10))
                .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("Keyboard"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.stock").value("20"));

        Mockito.verify(productService).createProduct(Mockito.any(Product.class));
    }

    @Test
    @WithMockUser(username = "aditya", roles = "ADMIN")
    void shouldAllowAdminToCreateProduct() {}
}
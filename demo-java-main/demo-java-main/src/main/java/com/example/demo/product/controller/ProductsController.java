package com.example.demo.product.controller;

import com.example.demo.product.dto.ProductsRequest;
import com.example.demo.product.entity.ProductsEntity;
import com.example.demo.product.service.ProductsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductsController {

    private final ProductsService productsService;

    public ProductsController(ProductsService productsService) {
        this.productsService = productsService;
    }

    @GetMapping
    public List<ProductsEntity> getAllProducts() {
        return productsService.getAllProducts();
    }

    @PostMapping("/create")
    public ProductsEntity createProduct(@RequestBody ProductsRequest request) {
        return productsService.createProduct(request);
    }
}
package com.example.demo.product.service;

import com.example.demo.product.dto.ProductsRequest;
import com.example.demo.product.entity.ProductsEntity;
import com.example.demo.product.repository.ProductsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductsService {

    private final ProductsRepository productsRepository;

    public ProductsService(ProductsRepository productsRepository) {
        this.productsRepository = productsRepository;
    }

    public List<ProductsEntity> getAllProducts() {
        return productsRepository.findAll();
    }

    public ProductsEntity createProduct(ProductsRequest productsRequest) {
        ProductsEntity productsEntity = new ProductsEntity();

        productsEntity.setCategoryId(productsRequest.getCategory_id());
        productsEntity.setName(productsRequest.getName());
        productsEntity.setDescription(productsRequest.getDescription());
        productsEntity.setPrice(productsRequest.getPrice());
        productsEntity.setStock(productsRequest.getStock());

        return productsRepository.save(productsEntity);
    }
}
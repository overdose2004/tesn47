package com.example.demo.product.controller;

import com.example.demo.product.dto.CategoriesRequest;
import com.example.demo.product.service.CategoriesService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/categories")
public class CategoriesController {
    private final CategoriesService categoriesService;

    public CategoriesController(CategoriesService categoriesService) {
        this.categoriesService = categoriesService;
    }

    @PostMapping("/create")
    public ResponseEntity<Void> create(@RequestBody CategoriesRequest categoriesRequest) {
        categoriesService.saveCategoriesRequest(categoriesRequest);
        return ResponseEntity.ok().build();
    }

}

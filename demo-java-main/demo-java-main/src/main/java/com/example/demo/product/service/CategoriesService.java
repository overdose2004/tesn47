package com.example.demo.product.service;

import com.example.demo.product.dto.CategoriesRequest;
import com.example.demo.product.entity.CategoriesEntity;
import com.example.demo.product.repository.CategoriesRepository;
import org.springframework.stereotype.Service;

@Service
public class CategoriesService {

    private final CategoriesRepository categoriesRepository;
    public CategoriesService (CategoriesRepository categoriesRepository) {
        this.categoriesRepository = categoriesRepository;
    }

    public void saveCategoriesRequest(CategoriesRequest categoriesRequest) {
        CategoriesEntity categoriesEntity = new CategoriesEntity();
        categoriesEntity.setName(categoriesRequest.getName());
        categoriesEntity.setDescription(categoriesRequest.getDescription());
        categoriesRepository.save(categoriesEntity);
    }
}




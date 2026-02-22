package com.example.demo.product.repository;

import com.example.demo.product.entity.ProductsEntity; // 1. ต้อง Import Entity มาด้วย
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
// 2. แก้ใน < > ให้เป็นชื่อ Entity และประเภทของ ID (Long หรือ Integer)
public interface ProductsRepository extends JpaRepository<ProductsEntity, Long> {
    // ห้ามใส่ชื่อ ProductsRepository ไว้ใน < > ตรงนี้เด็ดขาด
}
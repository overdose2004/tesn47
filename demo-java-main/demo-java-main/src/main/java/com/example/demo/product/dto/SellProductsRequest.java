package com.example.demo.product.dto;


import java.math.BigDecimal;

public class SellProductsRequest {
    private String name;
    private BigDecimal price;
    private Integer stock;
    private BigDecimal pay;

    public void setName(String name) {
        this.name = name;
    }

    
}

package com.example.demo.common.entity;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "item", schema = "public")
public class ItemEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    @Column(name = "shop_id")
    private Integer shopId;
    @Column(name = "name")
    private String name;
    @Column(name = "price")
    private Integer price;
    @Column(name = "active")
    private Boolean acive;
    @Column(name = "category")
    private String category;
    @Column(name = "model")
    private String model;

    public static List<Object> findByid(Long id) {
        return null;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setShopId(Integer shopId) {
        this.shopId = shopId;
    }

    public Integer getShopId() {
        return shopId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public Integer getPrice() {
        return price;
    }

    public void setAcive(Boolean acive) {
        this.acive = acive;
    }

    public Boolean getAcive() {
        return acive;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCategory() {
        return category;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getModel() {
        return model;
    }
}
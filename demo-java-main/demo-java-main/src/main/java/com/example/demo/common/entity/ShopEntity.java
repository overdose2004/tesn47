package com.example.demo.common.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "shop", schema = "public")
public class ShopEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    @Column(name = "name")
    private String name;
    @Column(name = "active")
    private Boolean acive;
    @Column(name = "zone")
    private String zone;
    @Column(name = "remark")
    private String remark;

    public static List<Object> findByid(Long id) {
        return null;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAcive(Boolean acive) {
        this.acive = acive;
    }

    public Boolean getAcive() {
        return acive;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getRemark() {
        return remark;
    }
}
package com.example.demo.common.repository;

import com.example.demo.common.entity.BasketEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface BasketRepositoy  extends CrudRepository <BasketEntity, Long> {
}

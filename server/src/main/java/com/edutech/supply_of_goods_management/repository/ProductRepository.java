package com.edutech.supply_of_goods_management.repository;

import com.edutech.supply_of_goods_management.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByManufacturer_Id(Long manufacturerId);
}   
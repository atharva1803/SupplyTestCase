package com.edutech.supply_of_goods_management.repository;

import com.edutech.supply_of_goods_management.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    List<Inventory> findByWholesaler_Id(Long wholesalerId);
    // List<Inventory> findByProduct_Id(Long productId);
}
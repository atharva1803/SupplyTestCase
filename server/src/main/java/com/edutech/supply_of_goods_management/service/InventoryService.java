package com.edutech.supply_of_goods_management.service;

import com.edutech.supply_of_goods_management.entity.Inventory;
import com.edutech.supply_of_goods_management.entity.Product;
import com.edutech.supply_of_goods_management.entity.User;
import com.edutech.supply_of_goods_management.exception.ResourceNotFoundException;
import com.edutech.supply_of_goods_management.repository.InventoryRepository;
import com.edutech.supply_of_goods_management.repository.ProductRepository;
import com.edutech.supply_of_goods_management.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {

    @Autowired private InventoryRepository inventoryRepo;
    @Autowired private ProductRepository productRepo;
    @Autowired private UserRepository userRepo;

    public Inventory addInventory(Long productId, Long wholesalerId, int stockQuantity) {
        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        User wholesaler = userRepo.findById(wholesalerId)
                .orElseThrow(() -> new ResourceNotFoundException("Wholesaler not found"));

        Inventory inv = new Inventory();
        inv.setProduct(product);
        inv.setWholesaler(wholesaler);
        inv.setStockQuantity(stockQuantity);

        return inventoryRepo.save(inv);
    }

    public Inventory updateStock(Long inventoryId, int stockQuantity) {
        Inventory inv = inventoryRepo.findById(inventoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Inventory not found"));
        inv.setStockQuantity(stockQuantity);
        return inventoryRepo.save(inv);
    }

    public List<Inventory> getInventoriesByWholesaler(Long wholesalerId) {
        return inventoryRepo.findByWholesaler_Id(wholesalerId);
    }
}
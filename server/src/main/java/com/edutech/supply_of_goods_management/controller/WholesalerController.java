package com.edutech.supply_of_goods_management.controller;

import com.edutech.supply_of_goods_management.entity.Inventory;
import com.edutech.supply_of_goods_management.entity.Order;
import com.edutech.supply_of_goods_management.entity.Product;
import com.edutech.supply_of_goods_management.service.InventoryService;
import com.edutech.supply_of_goods_management.service.OrderService;
import com.edutech.supply_of_goods_management.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wholesalers")
public class WholesalerController {

    @Autowired
    private ProductService productService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private InventoryService inventoryService;

    @GetMapping("/products")
    public List<Product> browseProducts() {
        return productService.getAllProducts();
    }

    @PostMapping("/order")
    public Order placeOrder(
            @RequestParam Long productId,
            @RequestParam Long userId,
            @RequestBody Order body
    ) {
        return orderService.placeOrder(userId, productId, body.getQuantity());
    }

    @PutMapping("/order/{id}")
    public Order updateOrder(
            @PathVariable Long id,
            @RequestParam String status
    ) {
        return orderService.updateOrderStatus(id, status);
    }

    @GetMapping("/orders")
    public List<Order> getOrders(@RequestParam Long userId) {
        return orderService.getOrdersByUser(userId);
    }

    @PostMapping("/inventories")
    public Inventory addInventory(
            @RequestParam Long productId,
            @RequestBody Inventory body
    ) {
        return inventoryService.addInventory(
                productId,
                body.getWholesalerId(),
                body.getStockQuantity()
        );
    }

    @PutMapping("/inventories/{id}")
    public Inventory updateInventory(
            @PathVariable Long id,
            @RequestParam int stockQuantity
    ) {
        return inventoryService.updateStock(id, stockQuantity);
    }

    @GetMapping("/inventories")
    public List<Inventory> getInventories(@RequestParam Long wholesalerId) {
        return inventoryService.getInventoriesByWholesaler(wholesalerId);
    }
}
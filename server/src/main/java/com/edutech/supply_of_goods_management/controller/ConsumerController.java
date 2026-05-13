package com.edutech.supply_of_goods_management.controller;

import com.edutech.supply_of_goods_management.entity.Feedback;
import com.edutech.supply_of_goods_management.entity.Order;
import com.edutech.supply_of_goods_management.entity.Product;
import com.edutech.supply_of_goods_management.service.FeedbackService;
import com.edutech.supply_of_goods_management.service.OrderService;
import com.edutech.supply_of_goods_management.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consumers")
public class ConsumerController {

    @Autowired
    private ProductService productService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private FeedbackService feedbackService;

    @GetMapping("/products")
    public List<Product> products() {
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

    @GetMapping("/orders")
    public List<Order> myOrders(@RequestParam Long userId) {
        return orderService.getOrdersByUser(userId);
    }

    @PostMapping("/order/{orderId}/feedback")
    public Feedback feedback(
            @PathVariable Long orderId,
            @RequestBody Feedback body
    ) {
        return feedbackService.addFeedback(
                orderId,
                body.getUserId(),   // ✅ FIXED
                body.getContent()
        );
    }
}
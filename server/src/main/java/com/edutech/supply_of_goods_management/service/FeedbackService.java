package com.edutech.supply_of_goods_management.service;

import com.edutech.supply_of_goods_management.entity.Feedback;
import com.edutech.supply_of_goods_management.entity.Order;
import com.edutech.supply_of_goods_management.entity.User;
import com.edutech.supply_of_goods_management.exception.ResourceNotFoundException;
import com.edutech.supply_of_goods_management.repository.FeedbackRepository;
import com.edutech.supply_of_goods_management.repository.OrderRepository;
import com.edutech.supply_of_goods_management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FeedbackService {

    @Autowired private FeedbackRepository feedbackRepo;
    @Autowired private OrderRepository orderRepo;
    @Autowired private UserRepository userRepo;

    public Feedback addFeedback(Long orderId, Long userId, String content) {
        Order order = orderRepo.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Feedback fb = new Feedback();
        fb.setOrder(order);
        fb.setUser(user);
        fb.setContent(content);     

        return feedbackRepo.save(fb);
    }
}
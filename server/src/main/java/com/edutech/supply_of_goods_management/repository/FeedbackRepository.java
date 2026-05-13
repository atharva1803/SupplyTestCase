package com.edutech.supply_of_goods_management.repository;

import com.edutech.supply_of_goods_management.entity.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    List<Feedback> findByOrder_Id(Long orderId);
    List<Feedback> findByUser_Id(Long userId);
}
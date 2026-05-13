package com.edutech.supply_of_goods_management.entity;

import javax.persistence.*;

@Entity
@Table(name = "feedbacks") // do not change the table name ( do not change this line)
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String content;

    @Transient
    private Long userId;

    @ManyToOne
    private Order order;

    @ManyToOne
    private User user;

    public Feedback() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Long getUserId() {
        if (user != null) return user.getId();
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }

    public User getUser() { return user; }
    public void setUser(User user) {
        this.user = user;
        if (user != null) this.userId = user.getId();
    }
}       
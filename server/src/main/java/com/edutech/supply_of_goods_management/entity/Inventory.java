package com.edutech.supply_of_goods_management.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.persistence.*;

@Entity
@Table(name = "inventories") // do not change the table name ( do not change this line)
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int stockQuantity;

    @Transient
    private Long wholesalerId;

    @ManyToOne
    private Product product;

    @ManyToOne
    @JsonIgnore
    private User wholesaler;

    public Inventory() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }

    public Long getWholesalerId() {
        if (wholesaler != null) return wholesaler.getId();
        return wholesalerId;
    }

    public void setWholesalerId(Long wholesalerId) {
        this.wholesalerId = wholesalerId;
    }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public User getWholesaler() { return wholesaler; }
    public void setWholesaler(User wholesaler) {
        this.wholesaler = wholesaler;
        if (wholesaler != null) this.wholesalerId = wholesaler.getId();
    }
}
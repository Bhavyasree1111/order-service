package com.company.order_service.entity;

import com.company.order_service.ORDER_STATUS;
import jakarta.persistence.*;

@Entity
@Table( name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long order_id;
    @Column(unique = true, nullable = false)
    private String order_name;
    @ManyToOne(fetch = FetchType.LAZY)
    private User order_owner;
    private Double order_price;
    private Double order_amount;
    private Double order_total;
    private ORDER_STATUS order_status;

    public User getOrder_owner() {
        return order_owner;
    }

    public void setOrder_owner(User order_owner) {
        this.order_owner = order_owner;
    }

    public Double getOrder_price() {
        return order_price;
    }

    public void setOrder_price(Double order_price) {
        this.order_price = order_price;
    }

    public Double getOrder_amount() {
        return order_amount;
    }

    public void setOrder_amount(Double order_amount) {
        this.order_amount = order_amount;
    }

    public Long getOrder_id() {
        return order_id;
    }

    public void setOrder_id(Long order_id) {
        this.order_id = order_id;
    }

    public String getOrder_name() {
        return order_name;
    }

    public void setOrder_name(String order_name) {
        this.order_name = order_name;
    }

    public Double getOrder_total() {
        return order_total;
    }

    public void setOrder_total(Double order_total) {
        this.order_total = order_total;
    }

    public ORDER_STATUS getOrder_status() {
        return order_status;
    }

    public void setOrder_status(ORDER_STATUS order_status) {
        this.order_status = order_status;
    }
}

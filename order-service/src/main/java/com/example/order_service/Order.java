package com.example.order_service;

public class Order {
    private int id;
    private String description;
    private int totalPrice;

    public Order(int id, String description, int totalPrice) {
        this.id = id;
        this.description = description;
        this.totalPrice = totalPrice;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(int totalPrice) {
        this.totalPrice = totalPrice;
    }
}

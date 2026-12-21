package com.example.web_flux.data;

public class Delivery {
    int id;
    int orderId;
    String address;
    String courierName;
    DeliveryStatus status;
    String orderDetails;
    
    public int getId() {
        return id;
    }
    public int getOrderId() {
        return orderId;
    }
    public String getAddress() {
        return address;
    }
    public String getCourierName() {
        return courierName;
    }
    public DeliveryStatus getStatus() {
        return status;
    }
    public String getOrderDetails() {
        return orderDetails;
    }
    public void setOrderDetails(OrderDto orderDetails) {
        this.orderDetails = orderDetails.toString();
    }
    public Delivery() {
    }

    public Delivery(int id, DeliveryDto deliveryDto) {
        this.id = id;
        this.address = deliveryDto.address();
        this.courierName = deliveryDto.courierName();
        this.orderId = deliveryDto.orderId();
        this.status = deliveryDto.status();
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public void setCourierName(String courierName) {
        this.courierName = courierName;
    }
    public void setStatus(DeliveryStatus status) {
        this.status = status;
    }
}

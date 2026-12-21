package com.example.web_flux.data;

public record DeliveryDto (
    int orderId,
    String address,
    String courierName,
    DeliveryStatus status
){}

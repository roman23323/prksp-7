package com.example.order_service;

public record OrderDto(
    String description,
    int totalPrice
) {}

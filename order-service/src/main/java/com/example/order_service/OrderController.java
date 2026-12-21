package com.example.order_service;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private Random random = new Random();

    private final Map<Integer, Order> orders = new HashMap<>() {{
        put(1, new Order(1, "Ноутбук и мышь", 85000));
        put(2, new Order(2, "Кофемашина", 42000));
    }};

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrder(@PathVariable int id) {
        Order order = orders.get(id);
        return order != null 
                ? ResponseEntity.ok(order) 
                : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody OrderDto orderDto) {
        Order newOrder = new Order(random.nextInt(1000), orderDto.description(), orderDto.totalPrice());
        orders.put(newOrder.getId(), newOrder);
        return ResponseEntity.ok(newOrder);
    }
}

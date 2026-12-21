package com.example.web_flux;

import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import com.example.web_flux.data.Delivery;
import com.example.web_flux.data.DeliveryDto;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class DeliveryRepository {
    ConcurrentHashMap<Integer, Delivery> deliveries = new ConcurrentHashMap<>();

    public Flux<Delivery> findAll() {
        return Flux.fromIterable(deliveries.values());
    }

    public Mono<Delivery> findById(int id) {
        return Mono.justOrEmpty(deliveries.get(id));
    }

    public Mono<Delivery> save(DeliveryDto deliveryDto) {
        int id = (new Random()).nextInt(10000);
        Delivery delivery = new Delivery(id, deliveryDto);
        deliveries.put(id, delivery);
        return Mono.just(delivery);
    }

    public Mono<Void> deleteById(int id) {
        deliveries.remove(id);
        return Mono.empty();
    }
}

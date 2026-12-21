package com.example.web_flux;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;

import com.example.web_flux.data.Delivery;
import com.example.web_flux.data.DeliveryDto;
import com.example.web_flux.data.OrderDto;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

@Service
public class DeliveryService {

    private final Sinks.Many<Delivery> statusSink = Sinks.many().multicast().onBackpressureBuffer();

    private final DeliveryRepository repository;
    private final WebClient orderWebClient;
    
    public DeliveryService(DeliveryRepository repository, WebClient orderWebClient) {
        this.repository = repository;
        this.orderWebClient = orderWebClient;
    }

    public Mono<Delivery> getDeliveryById(int id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(
                    new ResponseStatusException(HttpStatus.NOT_FOUND, "Доставка не найдена")
                ))
                .flatMap(delivery ->
                    orderWebClient.get()
                        .uri("/api/orders/{id}", delivery.getOrderId())
                        .retrieve()
                        .bodyToMono(OrderDto.class)
                        .onErrorResume(ex -> Mono.just(
                            new OrderDto(delivery.getOrderId(), "Не удалось", 0)
                        ))
                        .map(orderDto -> {
                            delivery.setOrderDetails(orderDto);
                            statusSink.tryEmitNext(delivery);
                            return delivery;
                        })
                );
    }

    public Flux<Delivery> getAllDeliveries() {
        return repository.findAll();
    }

    public Mono<Delivery> createDelivery(DeliveryDto delivery) {
        return repository.save(delivery);
    }

    public Mono<Void> deleteDelivery(int id) {
        return repository.deleteById(id);
    }

    public Mono<Delivery> updateDelivery(int id, DeliveryDto deliveryDto) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(
                    new ResponseStatusException(HttpStatus.NOT_FOUND, "Доставка не найдена")
                ))
                .flatMap(existingDelivery -> {
                    existingDelivery.setAddress(deliveryDto.address());
                    existingDelivery.setCourierName(deliveryDto.courierName());
                    existingDelivery.setStatus(deliveryDto.status());
                    statusSink.tryEmitNext(existingDelivery);
                    return Mono.just(existingDelivery);
                });
    }
    
    public Flux<Delivery> streamDelivery(int id) {
        Flux<Delivery> updates = statusSink.asFlux()
                .filter(delivery -> delivery.getId() == id);
        return Flux.concat(getDeliveryById(id), updates);
    }
}

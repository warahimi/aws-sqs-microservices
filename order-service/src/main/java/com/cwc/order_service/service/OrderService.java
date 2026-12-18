package com.cwc.order_service.service;



import com.cwc.order_service.dto.CreateOrderRequest;
import com.cwc.order_service.dto.OrderResponse;
import com.cwc.order_service.event.OrderCreatedEvent;
import com.cwc.order_service.messaging.OrderEventPublisher;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class OrderService {

    private final OrderEventPublisher publisher;

    public OrderService(OrderEventPublisher publisher) {
        this.publisher = publisher;
    }

    public OrderResponse createOrder(CreateOrderRequest request) {

        // Generate unique identifiers.
        String orderId = UUID.randomUUID().toString();
        String eventId = UUID.randomUUID().toString();

        // In a production application, persist the order
        // and an outbox event in a database transaction.

        OrderCreatedEvent event = new OrderCreatedEvent(
                eventId,
                orderId,
                request.customerId(),
                request.productId(),
                request.quantity(),
                Instant.now()
        );

        // Publish the event to the SQS queue.
        publisher.publish(event);

        // Return only after SQS accepts the message.
        return new OrderResponse(
                orderId,
                "ACCEPTED",
                "Order accepted for fulfillment"
        );
    }
}

package com.cwc.order_service.event;


import java.time.Instant;

public record OrderCreatedEvent(

        String eventId,
        String orderId,
        String customerId,
        String productId,
        int quantity,
        Instant createdAt

) {
}

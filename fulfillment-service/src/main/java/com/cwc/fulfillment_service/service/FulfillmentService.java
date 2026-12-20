package com.cwc.fulfillment_service.service;


import com.cwc.fulfillment_service.event.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Service
public class FulfillmentService {

    private static final Logger log =
            LoggerFactory.getLogger(FulfillmentService.class);

    // Demo-only duplicate protection.
    // In production, store processed event IDs in a database.
    private final ConcurrentMap<String, Boolean> processedEvents =
            new ConcurrentHashMap<>();

    public void processOrder(OrderCreatedEvent event) {

        processedEvents.computeIfAbsent(
                event.eventId(), eventId -> {

                    log.info("Processing order: {}", event.orderId());

                    // Simulate a processing failure for retry testing.
                    if ("FAIL".equalsIgnoreCase(event.productId())) {
                        throw new IllegalStateException(
                                "Unable to fulfill order: "
                                        + event.orderId()
                        );
                    }

                    // Simulate warehouse business operations.
                    log.info(
                            "Reserving inventory. Product: {}, Quantity: {}",
                            event.productId(),
                            event.quantity()
                    );

                    log.info(
                            "Preparing shipment for customer: {}",
                            event.customerId()
                    );

                    log.info(
                            "Order successfully fulfilled: {}",
                            event.orderId()
                    );

                    // Mark the event as processed only after success.
                    return true;
                });
    }
}
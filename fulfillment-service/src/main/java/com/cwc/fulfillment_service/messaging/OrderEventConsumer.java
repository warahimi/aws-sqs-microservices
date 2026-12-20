package com.cwc.fulfillment_service.messaging;


import com.cwc.fulfillment_service.event.OrderCreatedEvent;
import com.cwc.fulfillment_service.service.FulfillmentService;
import io.awspring.cloud.sqs.annotation.SqsListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class OrderEventConsumer {

    private static final Logger log =
            LoggerFactory.getLogger(OrderEventConsumer.class);

    private final FulfillmentService fulfillmentService;

    public OrderEventConsumer(
            FulfillmentService fulfillmentService) {

        this.fulfillmentService = fulfillmentService;
    }

    @SqsListener("${app.sqs.order-queue}")
    public void consume(OrderCreatedEvent event) {

        log.info(
                "Received order event. Event ID: {}, Order ID: {}",
                event.eventId(),
                event.orderId()
        );

        // Process the business logic.
        fulfillmentService.processOrder(event);

        // If this method finishes successfully, Spring Cloud
        // AWS schedules acknowledgement of the message.
        //
        // If an exception escapes this method, the message
        // is not acknowledged under the default ON_SUCCESS mode.
    }
}
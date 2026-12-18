package com.cwc.order_service.messaging;


import com.cwc.order_service.event.OrderCreatedEvent;
import io.awspring.cloud.sqs.operations.SqsTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class OrderEventPublisher {

    private static final Logger log =
            LoggerFactory.getLogger(OrderEventPublisher.class);

    private final SqsTemplate sqsTemplate;
    private final String queueName;

    public OrderEventPublisher(
            SqsTemplate sqsTemplate,
            @Value("${app.sqs.order-queue}") String queueName) {

        this.sqsTemplate = sqsTemplate;
        this.queueName = queueName;
    }

    public void publish(OrderCreatedEvent event) {

        // Serialize the event and send it to AWS SQS.
        var result = sqsTemplate.send(options -> options
                .queue(queueName)
                .payload(event));

        // This is reached after a successful send response.
        log.info(
                "Order event published. Order ID: {}, SQS Message ID: {}",
                event.orderId(),
                result.messageId()
        );
    }
}
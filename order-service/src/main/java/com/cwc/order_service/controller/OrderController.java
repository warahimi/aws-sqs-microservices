package com.cwc.order_service.controller;



import com.cwc.order_service.dto.CreateOrderRequest;
import com.cwc.order_service.dto.OrderResponse;
import com.cwc.order_service.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(
            @Valid @RequestBody CreateOrderRequest request) {

        OrderResponse response =
                orderService.createOrder(request);

        // HTTP 202: request accepted for asynchronous processing.
        return ResponseEntity.accepted().body(response);
    }
}

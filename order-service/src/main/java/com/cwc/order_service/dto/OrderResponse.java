package com.cwc.order_service.dto;


public record OrderResponse(
        String orderId,
        String status,
        String message
) {
}

package com.payments.orders.adapters.in.web.dto;

import java.math.BigDecimal;

public record CreateOrderResponse(
        String orderId,
        String status,
        BigDecimal totalAmount
) { }

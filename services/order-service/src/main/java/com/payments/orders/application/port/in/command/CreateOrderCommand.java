package com.payments.orders.application.port.in.command;

import java.math.BigDecimal;
import java.util.List;

public record CreateOrderCommand(
        String customerId,
        List<Item> items
) {
    public record Item(String productId, long quantity, BigDecimal unitPrice) { }
}

package com.payments.orders.domain.model;

import java.util.List;

public final class Order {
    private final OrderId id;
    private final String customerId;
    private final List<OrderItem> items;
    private final Money total;
    private final OrderStatus status;

    private Order(OrderId id, String customerId, List<OrderItem> items, Money total, OrderStatus status) {
        this.id = id;
        this.customerId = customerId;
        this.items = List.copyOf(items);
        this.total = total;
        this.status = status;
    }

    public static Order create(String customerId, List<OrderItem> items) {
        if (customerId == null || customerId.isBlank()) throw new IllegalArgumentException("customerId cannot be blank");
        if (items == null || items.isEmpty()) throw new IllegalArgumentException("items cannot be empty");

        Money total = items.stream()
                .map(OrderItem::lineTotal)
                .reduce(new Money(java.math.BigDecimal.ZERO), Money::add);

        return new Order(OrderId.newId(), customerId, items, total, OrderStatus.CREATED);
    }

    public OrderId id() {
        return id;
    }

    public String customerId() {
        return customerId;
    }

    public List<OrderItem> items() {
        return items;
    }

    public Money total() {
        return total;
    }

    public OrderStatus status() {
        return status;
    }
}

package com.payments.orders.domain.model;

import java.util.Objects;
import java.util.UUID;

public final class OrderId {
    private final String value;

    private OrderId(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("OrderId value cannot be blank");
        }
        this.value = value;
    }

    public static OrderId newId() {
        return new OrderId("ORD-" + UUID.randomUUID());
    }

    public static OrderId from(String value) {
        return new OrderId(value);
    }

    public String value() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OrderId orderId)) return false;
        return Objects.equals(value, orderId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}

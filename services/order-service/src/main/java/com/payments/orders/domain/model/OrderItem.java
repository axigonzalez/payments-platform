package com.payments.orders.domain.model;

import java.util.Objects;


public final class OrderItem {
    private final String productId;
    private final long quantity;
    private final Money unitPrice;

    public OrderItem(String productId, long quantity, Money unitPrice) {
        if (productId == null || productId.isBlank()) throw new IllegalArgumentException("productId cannot be blank");
        if (quantity <= 0) throw new IllegalArgumentException("quantity must be > 0");
        if (unitPrice == null) throw new IllegalArgumentException("unitPrice cannot be null");
        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String productId() {
        return productId;
    }

    public long quantity() {
        return quantity;
    }

    public Money unitPrice() {
        return unitPrice;
    }

    public Money lineTotal() {
        return unitPrice.multiply(quantity);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OrderItem orderItem)) return false;
        return quantity == orderItem.quantity
                && Objects.equals(productId, orderItem.productId)
                && Objects.equals(unitPrice, orderItem.unitPrice);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId, quantity, unitPrice);
    }
}

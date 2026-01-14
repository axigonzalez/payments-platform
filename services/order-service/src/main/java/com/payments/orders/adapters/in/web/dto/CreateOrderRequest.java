package com.payments.orders.adapters.in.web.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.math.BigDecimal;
import java.util.List;

public record CreateOrderRequest(
        @NotBlank String customerId,
        @NotEmpty List<Item> items
) {
    public record Item(
            @NotBlank String productId,
            @Min(1) long quantity,
            @DecimalMin(value = "0.0", inclusive = true) BigDecimal unitPrice
    ) { }
}

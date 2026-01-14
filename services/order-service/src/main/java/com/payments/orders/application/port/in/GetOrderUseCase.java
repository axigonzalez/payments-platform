package com.payments.orders.application.port.in;

import com.payments.orders.domain.model.Order;
import com.payments.orders.domain.model.OrderId;

import java.util.Optional;

public interface GetOrderUseCase {
    Optional<Order> getById(OrderId id);
}

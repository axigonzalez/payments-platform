package com.payments.orders.application.service;

import com.payments.orders.application.port.in.GetOrderUseCase;
import com.payments.orders.application.port.out.OrderRepositoryPort;
import com.payments.orders.domain.model.Order;
import com.payments.orders.domain.model.OrderId;

import java.util.Optional;

public class GetOrderService implements GetOrderUseCase {

    private final OrderRepositoryPort repository;

    public GetOrderService(OrderRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Order> getById(OrderId id) {
        return repository.findById(id);
    }
}

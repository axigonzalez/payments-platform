package com.payments.orders.application.service;

import com.payments.orders.application.port.in.CreateOrderUseCase;
import com.payments.orders.application.port.in.command.CreateOrderCommand;
import com.payments.orders.application.port.out.OrderRepositoryPort;
import com.payments.orders.domain.model.Money;
import com.payments.orders.domain.model.Order;
import com.payments.orders.domain.model.OrderItem;

import java.util.List;

public class CreateOrderService implements CreateOrderUseCase {

    private final OrderRepositoryPort orderRepository;

    public CreateOrderService(OrderRepositoryPort orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public Order create(CreateOrderCommand command) {
        if (command == null) throw new IllegalArgumentException("command cannot be null");
        if (command.customerId() == null || command.customerId().isBlank())
            throw new IllegalArgumentException("customerId cannot be blank");
        if (command.items() == null || command.items().isEmpty())
            throw new IllegalArgumentException("items cannot be empty");

        List<OrderItem> items = command.items().stream()
                .map(i -> new OrderItem(i.productId(), i.quantity(), new Money(i.unitPrice())))
                .toList();

        Order order = Order.create(command.customerId(), items);
        orderRepository.save(order);
        return order;
    }
}

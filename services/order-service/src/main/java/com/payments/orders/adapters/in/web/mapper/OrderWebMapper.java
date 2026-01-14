package com.payments.orders.adapters.in.web.mapper;

import com.payments.orders.adapters.in.web.dto.CreateOrderRequest;
import com.payments.orders.adapters.in.web.dto.CreateOrderResponse;
import com.payments.orders.application.port.in.command.CreateOrderCommand;
import com.payments.orders.domain.model.Order;

public class OrderWebMapper {

    public CreateOrderCommand toCommand(CreateOrderRequest request) {
        return new CreateOrderCommand(
                request.customerId(),
                request.items().stream()
                        .map(i -> new CreateOrderCommand.Item(i.productId(), i.quantity(), i.unitPrice()))
                        .toList()
        );
    }

    public CreateOrderResponse toResponse(Order order) {
        return new CreateOrderResponse(
                order.id().value(),
                order.status().name(),
                order.total().amount()
        );
    }
}

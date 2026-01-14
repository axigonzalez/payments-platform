package com.payments.orders.application.port.in;

import com.payments.orders.application.port.in.command.CreateOrderCommand;
import com.payments.orders.domain.model.Order;

public interface CreateOrderUseCase {
    Order create(CreateOrderCommand command);
}

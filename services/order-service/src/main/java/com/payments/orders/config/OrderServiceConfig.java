package com.payments.orders.config;

import com.payments.orders.adapters.out.persistence.inmemory.InMemoryOrderRepository;
import com.payments.orders.application.port.in.CreateOrderUseCase;
import com.payments.orders.application.port.in.GetOrderUseCase;
import com.payments.orders.application.port.out.OrderRepositoryPort;
import com.payments.orders.application.service.CreateOrderService;
import com.payments.orders.application.service.GetOrderService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OrderServiceConfig {

    @Bean
    public OrderRepositoryPort orderRepositoryPort() {
        return new InMemoryOrderRepository();
    }

    @Bean
    public CreateOrderUseCase createOrderUseCase(OrderRepositoryPort repositoryPort) {
        return new CreateOrderService(repositoryPort);
    }

    @Bean
    public GetOrderUseCase getOrderUseCase(OrderRepositoryPort repositoryPort) {
        return new GetOrderService(repositoryPort);
    }

}

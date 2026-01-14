package com.payments.orders.adapters.in.web;

import com.payments.orders.adapters.in.web.dto.CreateOrderRequest;
import com.payments.orders.adapters.in.web.dto.CreateOrderResponse;
import com.payments.orders.adapters.in.web.mapper.OrderWebMapper;
import com.payments.orders.application.port.in.CreateOrderUseCase;
import com.payments.orders.application.port.in.GetOrderUseCase;
import com.payments.orders.domain.model.Order;
import com.payments.orders.domain.model.OrderId;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final CreateOrderUseCase createOrderUseCase;

    private final GetOrderUseCase getOrderUseCase;

    private final OrderWebMapper mapper = new OrderWebMapper();

    public OrderController(CreateOrderUseCase createOrderUseCase, GetOrderUseCase getOrderUseCase) {
        this.createOrderUseCase = createOrderUseCase;
        this.getOrderUseCase = getOrderUseCase;
    }


    @PostMapping
    public ResponseEntity<CreateOrderResponse> create(@Valid @RequestBody CreateOrderRequest request) {
        Order created = createOrderUseCase.create(mapper.toCommand(request));
        CreateOrderResponse body = mapper.toResponse(created);

        return ResponseEntity
                .created(URI.create("/orders/" + body.orderId()))
                .body(body);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<CreateOrderResponse> getById(@PathVariable String orderId) {
        return getOrderUseCase
                .getById(OrderId.from(orderId))
                .map(mapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


}

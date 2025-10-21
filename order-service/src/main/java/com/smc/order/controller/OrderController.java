package com.smc.order.controller;

import com.smc.order.entity.Order;
import com.smc.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService service;

    @PostMapping
    public ResponseEntity<Long> create(@RequestBody Order order) {
        return ResponseEntity.ok(service.placeOrder(order));
    }
}

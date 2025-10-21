package com.smc.order.service;

import com.smc.common.event.OrderLineDTO;
import com.smc.common.event.OrderPlacedEvent;
import com.smc.order.entity.Order;
import com.smc.order.entity.OrderLine;
import com.smc.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository repo;
    private final KafkaTemplate<String, Object> kafka;

    public Long placeOrder(Order order) {
        if (order.getLines() != null) {
            for (OrderLine l : order.getLines()) {
                l.setOrder(order);
            }
        }

        Order saved = repo.save(order);

        List<OrderLineDTO> lineDtos = saved.getLines().stream()
                .map(l -> new OrderLineDTO(l.getMealId(), l.getQty(), l.getPrice()))
                .toList();

        OrderPlacedEvent event = new OrderPlacedEvent(
                saved.getId(),
                saved.getUserId(),
                lineDtos,
                Instant.now()
        );

        kafka.send("orders.placed", event);
        return saved.getId();
    }
}

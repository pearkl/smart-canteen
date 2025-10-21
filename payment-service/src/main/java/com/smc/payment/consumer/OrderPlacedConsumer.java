package com.smc.payment.consumer;

import com.smc.common.event.OrderPlacedEvent;
import com.smc.common.event.PaymentAuthorizedEvent;
import com.smc.common.event.PaymentFailedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class OrderPlacedConsumer {

    private final KafkaTemplate<String, Object> kafka;

    @KafkaListener(topics = "orders.placed", groupId = "payment-svc")
    public void onOrderPlaced(OrderPlacedEvent event) {
        double total = event.lines().stream()
                .mapToDouble(l -> l.qty() * l.price())
                .sum();

        if (total <= 100.0) {
            var auth = new PaymentAuthorizedEvent(
                    event.orderId(),
                    UUID.randomUUID().toString(),
                    Instant.now()
            );
            kafka.send("payments.authorized", auth);
            System.out.println("[PAYMENT] AUTHORIZED order=" + event.orderId() + " total=" + total);
        } else {
            var fail = new PaymentFailedEvent(
                    event.orderId(),
                    "Amount too high (" + total + ")",
                    Instant.now()
            );
            kafka.send("payments.failed", fail);
            System.out.println("[PAYMENT] FAILED order=" + event.orderId() + " total=" + total);
        }
    }
}

package com.smc.notification.consumer;

import com.smc.common.event.*;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentConsumer {

    @KafkaListener(topics = "payments.authorized", groupId = "notify-svc")
    public void onPaymentOk(PaymentAuthorizedEvent e) {
        System.out.println("[NOTIFY] Payment OK for order " + e.orderId());
    }

    @KafkaListener(topics = "payments.failed", groupId = "notify-svc")
    public void onPaymentFail(PaymentFailedEvent e) {
        System.out.println("[NOTIFY] Payment FAILED for order " + e.orderId() + ": " + e.reason());
    }
}

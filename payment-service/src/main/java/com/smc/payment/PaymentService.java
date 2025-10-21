package com.smc.payment;

import java.math.BigDecimal;
import java.time.Instant;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import com.smc.common.event.PaymentAuthorizedEvent;
import com.smc.common.event.PaymentFailedEvent;

@Service
@RequiredArgsConstructor
public class PaymentService {
  private final KafkaTemplate<String, Object> kafka;

  // called by REST
  public void handleManualPayment(Long orderId, BigDecimal amount, String method) {
    // simple rule: <= 100 authorized, else failed
    if (amount.compareTo(new BigDecimal("100")) <= 0) {
      kafka.send("payments.authorized",
          new PaymentAuthorizedEvent(orderId, "PAY-" + orderId, Instant.now()));
    } else {
      kafka.send("payments.failed",
          new PaymentFailedEvent(orderId, "Amount too high", Instant.now()));
    }
  }
}

package com.smc.payment;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

  private final PaymentService paymentService;

  @PostMapping
  public ResponseEntity<Void> create(@RequestBody PaymentRequest req) {
    paymentService.handleManualPayment(req.orderId(), req.amount(), req.method());
    return ResponseEntity.ok().build();
  }
}

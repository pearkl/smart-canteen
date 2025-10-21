package com.smc.common.event;

import java.time.Instant;

public record PaymentAuthorizedEvent(Long orderId, String paymentId, Instant occurredAt) {}

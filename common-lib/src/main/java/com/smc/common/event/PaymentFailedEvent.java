package com.smc.common.event;

import java.time.Instant;

public record PaymentFailedEvent(Long orderId, String reason, Instant occurredAt) {}

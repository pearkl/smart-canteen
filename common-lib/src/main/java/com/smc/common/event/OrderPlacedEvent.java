package com.smc.common.event;

import java.time.Instant;
import java.util.List;

public record OrderPlacedEvent(Long orderId, Long userId, List<OrderLineDTO> lines, Instant occurredAt) {}

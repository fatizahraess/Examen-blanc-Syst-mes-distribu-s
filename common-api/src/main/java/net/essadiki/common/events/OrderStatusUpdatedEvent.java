package net.essadiki.common.events;

import net.essadiki.common.enums.OrderStatus;

public record OrderStatusUpdatedEvent(
        String id,
        OrderStatus status
) {}
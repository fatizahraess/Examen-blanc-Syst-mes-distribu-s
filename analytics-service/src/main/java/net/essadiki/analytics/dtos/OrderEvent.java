package net.essadiki.analytics.dtos;

public record OrderEvent(
        String orderId,
        double total
) {}
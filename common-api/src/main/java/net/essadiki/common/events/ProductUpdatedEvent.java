package net.essadiki.common.events;

import net.essadiki.common.enums.ProductStatus;

public record ProductUpdatedEvent(
        String id,
        String name,
        double price,
        int quantity,
        ProductStatus status,
        String categoryId
) {}
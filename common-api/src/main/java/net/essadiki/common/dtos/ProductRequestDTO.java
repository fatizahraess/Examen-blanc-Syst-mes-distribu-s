package net.essadiki.common.dtos;

import net.essadiki.common.enums.ProductStatus;

public record ProductRequestDTO(
        String name,
        double price,
        int quantity,
        ProductStatus status,
        String categoryId
) {}
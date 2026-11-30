package net.essadiki.common.dtos;

public record OrderItemRequestDTO(
        String productId,
        int quantity,
        double unitPrice,
        double discount
) {}
package net.essadiki.common.dtos;

public record OrderItemResponseDTO(
        String id,
        String productId,
        int quantity,
        double unitPrice,
        double discount
) {}
package net.essadiki.common.dtos;

import net.essadiki.common.enums.OrderStatus;

import java.time.LocalDate;
import java.util.List;

public record OrderResponseDTO(
        String id,
        String customerId,
        LocalDate orderDate,
        LocalDate deliveryDate,
        String deliveryAddress,
        OrderStatus status,
        List<OrderItemResponseDTO> items,
        double total
) {}
package net.essadiki.common.events;

import net.essadiki.common.dtos.OrderItemResponseDTO;
import net.essadiki.common.enums.OrderStatus;

import java.time.LocalDate;
import java.util.List;

public record OrderCreatedEvent(
        String id,
        String customerId,
        LocalDate orderDate,
        LocalDate deliveryDate,
        String deliveryAddress,
        OrderStatus status,
        List<OrderItemResponseDTO> items,
        double total
) {}
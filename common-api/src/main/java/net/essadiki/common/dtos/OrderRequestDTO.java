package net.essadiki.common.dtos;

import java.time.LocalDate;
import java.util.List;

public record OrderRequestDTO(
        String customerId,
        LocalDate deliveryDate,
        String deliveryAddress,
        List<OrderItemRequestDTO> items
) {}
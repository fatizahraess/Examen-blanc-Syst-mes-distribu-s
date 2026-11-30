package net.essadiki.common.dtos;

import net.essadiki.common.enums.OrderStatus;

public record OrderStatusRequestDTO(
        OrderStatus status
) {}
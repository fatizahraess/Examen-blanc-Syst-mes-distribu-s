package net.essadiki.common.commands;

import net.essadiki.common.dtos.OrderItemResponseDTO;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDate;
import java.util.List;

public record CreateOrderCommand(
        @TargetAggregateIdentifier String id,
        String customerId,
        LocalDate orderDate,
        LocalDate deliveryDate,
        String deliveryAddress,
        List<OrderItemResponseDTO> items
) {}
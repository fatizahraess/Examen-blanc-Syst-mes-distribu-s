package net.essadiki.common.commands;

import net.essadiki.common.enums.OrderStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record UpdateOrderStatusCommand(
        @TargetAggregateIdentifier String id,
        OrderStatus status
) {}
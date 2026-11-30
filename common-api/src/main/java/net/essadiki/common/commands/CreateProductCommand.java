package net.essadiki.common.commands;

import net.essadiki.common.enums.ProductStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CreateProductCommand(
        @TargetAggregateIdentifier String id,
        String name,
        double price,
        int quantity,
        ProductStatus status,
        String categoryId
) {}
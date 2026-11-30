package net.essadiki.common.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record DeleteProductCommand(
        @TargetAggregateIdentifier String id
) {}
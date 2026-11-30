package net.essadiki.common.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record DeleteCustomerCommand(
        @TargetAggregateIdentifier String id
) {}
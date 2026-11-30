package net.essadiki.inventorycommand.aggregates;

import net.essadiki.common.commands.*;
import net.essadiki.common.events.*;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class CategoryAggregate {

    @AggregateIdentifier
    private String id;

    private String name;
    private String description;

    public CategoryAggregate() {
    }

    @CommandHandler
    public CategoryAggregate(CreateCategoryCommand command) {

        if (command.name() == null || command.name().isBlank()) {
            throw new IllegalArgumentException(
                    "Category name is required"
            );
        }

        AggregateLifecycle.apply(new CategoryCreatedEvent(
                command.id(),
                command.name(),
                command.description()
        ));
    }

    @CommandHandler
    public void handle(UpdateCategoryCommand command) {

        if (command.name() == null || command.name().isBlank()) {
            throw new IllegalArgumentException(
                    "Category name is required"
            );
        }

        AggregateLifecycle.apply(new CategoryUpdatedEvent(
                command.id(),
                command.name(),
                command.description()
        ));
    }

    @EventSourcingHandler
    public void on(CategoryCreatedEvent event) {
        this.id = event.id();
        this.name = event.name();
        this.description = event.description();
    }

    @EventSourcingHandler
    public void on(CategoryUpdatedEvent event) {
        this.name = event.name();
        this.description = event.description();
    }
}
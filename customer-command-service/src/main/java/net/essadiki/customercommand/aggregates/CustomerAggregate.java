package net.essadiki.customercommand.aggregates;

import net.essadiki.common.commands.*;
import net.essadiki.common.events.*;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class CustomerAggregate {

    @AggregateIdentifier
    private String id;

    private String name;
    private String address;
    private String email;
    private String phone;

    public CustomerAggregate() {
    }

    @CommandHandler
    public CustomerAggregate(CreateCustomerCommand command) {

        if (command.name() == null || command.name().isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }

        AggregateLifecycle.apply(new CustomerCreatedEvent(
                command.id(),
                command.name(),
                command.address(),
                command.email(),
                command.phone()
        ));
    }

    @CommandHandler
    public void handle(UpdateCustomerCommand command) {

        if (command.name() == null || command.name().isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }

        AggregateLifecycle.apply(new CustomerUpdatedEvent(
                command.id(),
                command.name(),
                command.address(),
                command.email(),
                command.phone()
        ));
    }

    @CommandHandler
    public void handle(DeleteCustomerCommand command) {

        AggregateLifecycle.apply(new CustomerDeletedEvent(
                command.id()
        ));
    }

    @EventSourcingHandler
    public void on(CustomerCreatedEvent event) {

        this.id = event.id();
        this.name = event.name();
        this.address = event.address();
        this.email = event.email();
        this.phone = event.phone();
    }

    @EventSourcingHandler
    public void on(CustomerUpdatedEvent event) {

        this.name = event.name();
        this.address = event.address();
        this.email = event.email();
        this.phone = event.phone();
    }

    @EventSourcingHandler
    public void on(CustomerDeletedEvent event) {

        AggregateLifecycle.markDeleted();
    }
}
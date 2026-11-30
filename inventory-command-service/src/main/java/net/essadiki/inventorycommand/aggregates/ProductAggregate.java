package net.essadiki.inventorycommand.aggregates;

import net.essadiki.common.commands.*;
import net.essadiki.common.events.*;
import net.essadiki.common.enums.ProductStatus;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class ProductAggregate {

    @AggregateIdentifier
    private String id;

    private String name;
    private double price;
    private int quantity;
    private ProductStatus status;
    private String categoryId;

    public ProductAggregate() {
    }

    @CommandHandler
    public ProductAggregate(CreateProductCommand command) {

        validate(
                command.name(),
                command.price(),
                command.quantity(),
                command.status(),
                command.categoryId()
        );

        AggregateLifecycle.apply(new ProductCreatedEvent(
                command.id(),
                command.name(),
                command.price(),
                command.quantity(),
                command.status(),
                command.categoryId()
        ));
    }

    @CommandHandler
    public void handle(UpdateProductCommand command) {

        validate(
                command.name(),
                command.price(),
                command.quantity(),
                command.status(),
                command.categoryId()
        );

        AggregateLifecycle.apply(new ProductUpdatedEvent(
                command.id(),
                command.name(),
                command.price(),
                command.quantity(),
                command.status(),
                command.categoryId()
        ));
    }

    @CommandHandler
    public void handle(DeleteProductCommand command) {

        AggregateLifecycle.apply(new ProductDeletedEvent(
                command.id()
        ));
    }

    @EventSourcingHandler
    public void on(ProductCreatedEvent event) {

        this.id = event.id();
        this.name = event.name();
        this.price = event.price();
        this.quantity = event.quantity();
        this.status = event.status();
        this.categoryId = event.categoryId();
    }

    @EventSourcingHandler
    public void on(ProductUpdatedEvent event) {

        this.name = event.name();
        this.price = event.price();
        this.quantity = event.quantity();
        this.status = event.status();
        this.categoryId = event.categoryId();
    }

    @EventSourcingHandler
    public void on(ProductDeletedEvent event) {
        AggregateLifecycle.markDeleted();
    }

    private void validate(
            String name,
            double price,
            int quantity,
            ProductStatus status,
            String categoryId) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Product name is required"
            );
        }

        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException(
                    "Invalid product price"
            );
        }

        if (quantity < 0) {
            throw new IllegalArgumentException(
                    "Invalid product quantity"
            );
        }

        if (status == null) {
            throw new IllegalArgumentException(
                    "Product status is required"
            );
        }

        if (categoryId == null || categoryId.isBlank()) {
            throw new IllegalArgumentException(
                    "Category is required"
            );
        }
    }
}
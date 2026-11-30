package net.essadiki.ordercommand.aggregates;

import net.essadiki.common.commands.*;
import net.essadiki.common.events.*;
import net.essadiki.common.dtos.OrderItemResponseDTO;
import net.essadiki.common.enums.OrderStatus;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.LocalDate;
import java.util.List;

@Aggregate
public class OrderAggregate {

    @AggregateIdentifier
    private String id;

    private String customerId;
    private LocalDate orderDate;
    private LocalDate deliveryDate;
    private String deliveryAddress;
    private OrderStatus status;
    private List<OrderItemResponseDTO> items;
    private double total;

    public OrderAggregate() {
    }

    @CommandHandler
    public OrderAggregate(CreateOrderCommand command) {

        if (command.customerId() == null
                || command.customerId().isBlank()) {
            throw new IllegalArgumentException(
                    "Customer is required"
            );
        }

        if (command.items() == null
                || command.items().isEmpty()) {
            throw new IllegalArgumentException(
                    "Order must contain at least one item"
            );
        }

        for (OrderItemResponseDTO item : command.items()) {

            if (item.productId() == null
                    || item.productId().isBlank()
                    || item.quantity() <= 0
                    || !Double.isFinite(item.unitPrice())
                    || item.unitPrice() < 0
                    || !Double.isFinite(item.discount())
                    || item.discount() < 0
                    || item.discount() > 100) {

                throw new IllegalArgumentException(
                        "Invalid order item"
                );
            }
        }

        double total = command.items()
                .stream()
                .mapToDouble(item ->
                        item.quantity()
                                * item.unitPrice()
                                * (1 - item.discount() / 100))
                .sum();

        AggregateLifecycle.apply(new OrderCreatedEvent(
                command.id(),
                command.customerId(),
                command.orderDate(),
                command.deliveryDate(),
                command.deliveryAddress(),
                OrderStatus.CREE,
                command.items(),
                total
        ));
    }

    @CommandHandler
    public void handle(UpdateOrderStatusCommand command) {

        if (command.status() == null) {
            throw new IllegalArgumentException(
                    "Status is required"
            );
        }

        if (status == OrderStatus.LIVREE
                || status == OrderStatus.ABANDONNEE) {

            throw new IllegalStateException(
                    "Order is already closed"
            );
        }

        AggregateLifecycle.apply(
                new OrderStatusUpdatedEvent(
                        command.id(),
                        command.status()
                )
        );
    }

    @EventSourcingHandler
    public void on(OrderCreatedEvent event) {

        this.id = event.id();
        this.customerId = event.customerId();
        this.orderDate = event.orderDate();
        this.deliveryDate = event.deliveryDate();
        this.deliveryAddress = event.deliveryAddress();
        this.status = event.status();
        this.items = event.items();
        this.total = event.total();
    }

    @EventSourcingHandler
    public void on(OrderStatusUpdatedEvent event) {

        this.status = event.status();
    }
}
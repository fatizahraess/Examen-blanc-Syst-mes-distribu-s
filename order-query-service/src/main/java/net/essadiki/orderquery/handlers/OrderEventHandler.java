package net.essadiki.orderquery.handlers;

import net.essadiki.common.events.*;
import net.essadiki.common.dtos.OrderItemResponseDTO;
import net.essadiki.orderquery.entities.Order;
import net.essadiki.orderquery.entities.OrderItem;
import net.essadiki.orderquery.repositories.OrderRepository;

import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@ProcessingGroup("order-group")
@Transactional
public class OrderEventHandler {

    private final OrderRepository orderRepository;

    public OrderEventHandler(
            OrderRepository orderRepository) {

        this.orderRepository = orderRepository;
    }

    @EventHandler
    public void on(OrderCreatedEvent event) {

        Order order = new Order(
                event.id(),
                event.customerId(),
                event.orderDate(),
                event.deliveryDate(),
                event.deliveryAddress(),
                event.status(),
                event.total()
        );

        for (OrderItemResponseDTO dto : event.items()) {

            OrderItem item = new OrderItem(
                    dto.id(),
                    dto.productId(),
                    dto.quantity(),
                    dto.unitPrice(),
                    dto.discount()
            );

            order.addItem(item);
        }

        orderRepository.save(order);
    }

    @EventHandler
    public void on(OrderStatusUpdatedEvent event) {

        Order order = orderRepository
                .findById(event.id())
                .orElseThrow();

        order.setStatus(event.status());

        orderRepository.save(order);
    }
}
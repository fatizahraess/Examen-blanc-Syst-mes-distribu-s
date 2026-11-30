package net.essadiki.orderquery.handlers;

import net.essadiki.common.dtos.*;
import net.essadiki.common.queries.*;
import net.essadiki.orderquery.entities.Order;
import net.essadiki.orderquery.repositories.OrderRepository;

import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Transactional(readOnly = true)
public class OrderQueryHandler {

    private final OrderRepository orderRepository;

    public OrderQueryHandler(
            OrderRepository orderRepository) {

        this.orderRepository = orderRepository;
    }

    @QueryHandler
    public List<OrderResponseDTO> handle(
            GetAllOrdersQuery query) {

        return orderRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @QueryHandler
    public OrderResponseDTO handle(
            GetOrderByIdQuery query) {

        return orderRepository.findById(query.id())
                .map(this::toDTO)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Order not found"
                        )
                );
    }

    @QueryHandler
    public List<OrderResponseDTO> handle(
            GetOrdersByCustomerQuery query) {

        return orderRepository
                .findByCustomerId(query.customerId())
                .stream()
                .map(this::toDTO)
                .toList();
    }

    private OrderResponseDTO toDTO(Order order) {

        List<OrderItemResponseDTO> items =
                order.getItems()
                        .stream()
                        .map(item -> new OrderItemResponseDTO(
                                item.getId(),
                                item.getProductId(),
                                item.getQuantity(),
                                item.getUnitPrice(),
                                item.getDiscount()
                        ))
                        .toList();

        return new OrderResponseDTO(
                order.getId(),
                order.getCustomerId(),
                order.getOrderDate(),
                order.getDeliveryDate(),
                order.getDeliveryAddress(),
                order.getStatus(),
                items,
                order.getTotal()
        );
    }
}
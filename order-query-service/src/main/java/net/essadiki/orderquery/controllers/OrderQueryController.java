package net.essadiki.orderquery.controllers;

import net.essadiki.common.dtos.OrderResponseDTO;
import net.essadiki.common.queries.*;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/orders")
public class OrderQueryController {

    private final QueryGateway queryGateway;

    public OrderQueryController(
            QueryGateway queryGateway) {

        this.queryGateway = queryGateway;
    }

    @GetMapping
    public CompletableFuture<List<OrderResponseDTO>>
    getAllOrders() {

        return queryGateway.query(
                new GetAllOrdersQuery(),
                ResponseTypes.multipleInstancesOf(
                        OrderResponseDTO.class
                )
        );
    }

    @GetMapping("/{id}")
    public CompletableFuture<OrderResponseDTO>
    getOrderById(@PathVariable String id) {

        return queryGateway.query(
                new GetOrderByIdQuery(id),
                ResponseTypes.instanceOf(
                        OrderResponseDTO.class
                )
        );
    }

    @GetMapping("/customer/{customerId}")
    public CompletableFuture<List<OrderResponseDTO>>
    getOrdersByCustomer(@PathVariable String customerId) {

        return queryGateway.query(
                new GetOrdersByCustomerQuery(customerId),
                ResponseTypes.multipleInstancesOf(
                        OrderResponseDTO.class
                )
        );
    }
}
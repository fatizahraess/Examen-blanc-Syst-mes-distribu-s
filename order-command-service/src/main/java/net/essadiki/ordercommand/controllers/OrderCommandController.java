package net.essadiki.ordercommand.controllers;

import net.essadiki.common.commands.*;
import net.essadiki.common.dtos.*;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/orders")
public class OrderCommandController {

    private final CommandGateway commandGateway;

    public OrderCommandController(
            CommandGateway commandGateway) {

        this.commandGateway = commandGateway;
    }

    @PostMapping
    public CompletableFuture<String> createOrder(
            @RequestBody OrderRequestDTO request) {

        String id = UUID.randomUUID().toString();

        List<OrderItemResponseDTO> items =
                request.items() == null
                        ? List.of()
                        : request.items()
                        .stream()
                        .map(item -> new OrderItemResponseDTO(
                                UUID.randomUUID().toString(),
                                item.productId(),
                                item.quantity(),
                                item.unitPrice(),
                                item.discount()
                        ))
                        .toList();

        return commandGateway.send(
                new CreateOrderCommand(
                        id,
                        request.customerId(),
                        LocalDate.now(),
                        request.deliveryDate(),
                        request.deliveryAddress(),
                        items
                )
        );
    }

    @PutMapping("/{id}/status")
    public CompletableFuture<Void> updateStatus(
            @PathVariable String id,
            @RequestBody OrderStatusRequestDTO request) {

        return commandGateway.send(
                new UpdateOrderStatusCommand(
                        id,
                        request.status()
                )
        );
    }
}
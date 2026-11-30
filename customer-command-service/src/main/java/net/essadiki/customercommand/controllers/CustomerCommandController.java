package net.essadiki.customercommand.controllers;

import net.essadiki.common.commands.*;
import net.essadiki.common.dtos.CustomerRequestDTO;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/customers")
public class CustomerCommandController {

    private final CommandGateway commandGateway;

    public CustomerCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    public CompletableFuture<String> createCustomer(
            @RequestBody CustomerRequestDTO request) {

        String id = UUID.randomUUID().toString();

        return commandGateway.send(new CreateCustomerCommand(
                id,
                request.name(),
                request.address(),
                request.email(),
                request.phone()
        ));
    }

    @PutMapping("/{id}")
    public CompletableFuture<Void> updateCustomer(
            @PathVariable String id,
            @RequestBody CustomerRequestDTO request) {

        return commandGateway.send(new UpdateCustomerCommand(
                id,
                request.name(),
                request.address(),
                request.email(),
                request.phone()
        ));
    }

    @DeleteMapping("/{id}")
    public CompletableFuture<Void> deleteCustomer(
            @PathVariable String id) {

        return commandGateway.send(new DeleteCustomerCommand(id));
    }
}
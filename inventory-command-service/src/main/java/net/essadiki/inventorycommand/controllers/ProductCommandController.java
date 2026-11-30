package net.essadiki.inventorycommand.controllers;

import net.essadiki.common.commands.*;
import net.essadiki.common.dtos.ProductRequestDTO;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/products")
public class ProductCommandController {

    private final CommandGateway commandGateway;

    public ProductCommandController(
            CommandGateway commandGateway) {

        this.commandGateway = commandGateway;
    }

    @PostMapping
    public CompletableFuture<String> createProduct(
            @RequestBody ProductRequestDTO request) {

        String id = UUID.randomUUID().toString();

        return commandGateway.send(new CreateProductCommand(
                id,
                request.name(),
                request.price(),
                request.quantity(),
                request.status(),
                request.categoryId()
        ));
    }

    @PutMapping("/{id}")
    public CompletableFuture<Void> updateProduct(
            @PathVariable String id,
            @RequestBody ProductRequestDTO request) {

        return commandGateway.send(new UpdateProductCommand(
                id,
                request.name(),
                request.price(),
                request.quantity(),
                request.status(),
                request.categoryId()
        ));
    }

    @DeleteMapping("/{id}")
    public CompletableFuture<Void> deleteProduct(
            @PathVariable String id) {

        return commandGateway.send(
                new DeleteProductCommand(id)
        );
    }
}
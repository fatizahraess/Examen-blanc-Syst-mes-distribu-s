package net.essadiki.inventoryquery.controllers;

import net.essadiki.common.dtos.*;
import net.essadiki.common.queries.*;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries")
public class InventoryQueryController {

    private final QueryGateway queryGateway;

    public InventoryQueryController(
            QueryGateway queryGateway) {

        this.queryGateway = queryGateway;
    }

    @GetMapping("/categories")
    public CompletableFuture<List<CategoryResponseDTO>>
    getAllCategories() {

        return queryGateway.query(
                new GetAllCategoriesQuery(),
                ResponseTypes.multipleInstancesOf(
                        CategoryResponseDTO.class
                )
        );
    }

    @GetMapping("/categories/{id}")
    public CompletableFuture<CategoryResponseDTO>
    getCategoryById(@PathVariable String id) {

        return queryGateway.query(
                new GetCategoryByIdQuery(id),
                ResponseTypes.instanceOf(
                        CategoryResponseDTO.class
                )
        );
    }

    @GetMapping("/products")
    public CompletableFuture<List<ProductResponseDTO>>
    getAllProducts() {

        return queryGateway.query(
                new GetAllProductsQuery(),
                ResponseTypes.multipleInstancesOf(
                        ProductResponseDTO.class
                )
        );
    }

    @GetMapping("/products/{id}")
    public CompletableFuture<ProductResponseDTO>
    getProductById(@PathVariable String id) {

        return queryGateway.query(
                new GetProductByIdQuery(id),
                ResponseTypes.instanceOf(
                        ProductResponseDTO.class
                )
        );
    }
}
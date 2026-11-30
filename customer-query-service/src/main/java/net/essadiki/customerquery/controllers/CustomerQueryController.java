package net.essadiki.customerquery.controllers;

import net.essadiki.common.dtos.CustomerResponseDTO;
import net.essadiki.common.queries.*;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/customers")
public class CustomerQueryController {

    private final QueryGateway queryGateway;

    public CustomerQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping
    public CompletableFuture<List<CustomerResponseDTO>>
    getAllCustomers() {

        return queryGateway.query(
                new GetAllCustomersQuery(),
                ResponseTypes.multipleInstancesOf(
                        CustomerResponseDTO.class
                )
        );
    }

    @GetMapping("/{id}")
    public CompletableFuture<CustomerResponseDTO>
    getCustomerById(@PathVariable String id) {

        return queryGateway.query(
                new GetCustomerByIdQuery(id),
                ResponseTypes.instanceOf(
                        CustomerResponseDTO.class
                )
        );
    }
}
package net.essadiki.customerquery.handlers;

import net.essadiki.common.dtos.CustomerResponseDTO;
import net.essadiki.common.queries.*;
import net.essadiki.customerquery.entities.Customer;
import net.essadiki.customerquery.repositories.CustomerRepository;

import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CustomerQueryHandler {

    private final CustomerRepository customerRepository;

    public CustomerQueryHandler(
            CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @QueryHandler
    public List<CustomerResponseDTO> handle(
            GetAllCustomersQuery query) {

        return customerRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @QueryHandler
    public CustomerResponseDTO handle(
            GetCustomerByIdQuery query) {

        return customerRepository.findById(query.id())
                .map(this::toDTO)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Customer not found"
                        )
                );
    }

    private CustomerResponseDTO toDTO(Customer customer) {

        return new CustomerResponseDTO(
                customer.getId(),
                customer.getName(),
                customer.getAddress(),
                customer.getEmail(),
                customer.getPhone()
        );
    }
}
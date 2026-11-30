package net.essadiki.customerquery.handlers;

import net.essadiki.common.events.*;
import net.essadiki.customerquery.entities.Customer;
import net.essadiki.customerquery.repositories.CustomerRepository;

import org.axonframework.eventhandling.EventHandler;
import org.axonframework.config.ProcessingGroup;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@ProcessingGroup("customer-group")
@Transactional
public class CustomerEventHandler {

    private final CustomerRepository customerRepository;

    public CustomerEventHandler(
            CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @EventHandler
    public void on(CustomerCreatedEvent event) {

        Customer customer = new Customer(
                event.id(),
                event.name(),
                event.address(),
                event.email(),
                event.phone()
        );

        customerRepository.save(customer);
    }

    @EventHandler
    public void on(CustomerUpdatedEvent event) {

        Customer customer = customerRepository
                .findById(event.id())
                .orElseThrow();

        customer.setName(event.name());
        customer.setAddress(event.address());
        customer.setEmail(event.email());
        customer.setPhone(event.phone());

        customerRepository.save(customer);
    }

    @EventHandler
    public void on(CustomerDeletedEvent event) {

        customerRepository.deleteById(event.id());
    }
}
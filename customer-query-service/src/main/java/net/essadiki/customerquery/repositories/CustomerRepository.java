package net.essadiki.customerquery.repositories;

import net.essadiki.customerquery.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository
        extends JpaRepository<Customer, String> {
}
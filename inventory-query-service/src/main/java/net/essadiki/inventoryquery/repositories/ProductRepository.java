package net.essadiki.inventoryquery.repositories;

import net.essadiki.inventoryquery.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
        extends JpaRepository<Product, String> {
}
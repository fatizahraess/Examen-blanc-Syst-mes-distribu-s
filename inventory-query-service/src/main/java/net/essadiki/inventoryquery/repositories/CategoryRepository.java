package net.essadiki.inventoryquery.repositories;

import net.essadiki.inventoryquery.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository
        extends JpaRepository<Category, String> {
}
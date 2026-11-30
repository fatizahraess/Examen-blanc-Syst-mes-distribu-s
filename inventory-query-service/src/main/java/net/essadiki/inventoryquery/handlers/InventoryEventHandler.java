package net.essadiki.inventoryquery.handlers;

import net.essadiki.common.events.*;
import net.essadiki.inventoryquery.entities.*;
import net.essadiki.inventoryquery.repositories.*;

import org.axonframework.eventhandling.EventHandler;
import org.axonframework.config.ProcessingGroup;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@ProcessingGroup("inventory-group")
@Transactional
public class InventoryEventHandler {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public InventoryEventHandler(
            CategoryRepository categoryRepository,
            ProductRepository productRepository) {

        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    @EventHandler
    public void on(CategoryCreatedEvent event) {

        Category category = new Category(
                event.id(),
                event.name(),
                event.description()
        );

        categoryRepository.save(category);
    }

    @EventHandler
    public void on(CategoryUpdatedEvent event) {

        Category category = categoryRepository
                .findById(event.id())
                .orElseThrow();

        category.setName(event.name());
        category.setDescription(event.description());

        categoryRepository.save(category);
    }

    @EventHandler
    public void on(ProductCreatedEvent event) {

        Product product = new Product(
                event.id(),
                event.name(),
                event.price(),
                event.quantity(),
                event.status(),
                event.categoryId()
        );

        productRepository.save(product);
    }

    @EventHandler
    public void on(ProductUpdatedEvent event) {

        Product product = productRepository
                .findById(event.id())
                .orElseThrow();

        product.setName(event.name());
        product.setPrice(event.price());
        product.setQuantity(event.quantity());
        product.setStatus(event.status());
        product.setCategoryId(event.categoryId());

        productRepository.save(product);
    }

    @EventHandler
    public void on(ProductDeletedEvent event) {

        productRepository.deleteById(event.id());
    }
}
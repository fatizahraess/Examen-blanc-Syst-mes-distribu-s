package net.essadiki.inventoryquery.handlers;

import net.essadiki.common.dtos.*;
import net.essadiki.common.queries.*;
import net.essadiki.inventoryquery.entities.*;
import net.essadiki.inventoryquery.repositories.*;

import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class InventoryQueryHandler {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public InventoryQueryHandler(
            CategoryRepository categoryRepository,
            ProductRepository productRepository) {

        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    @QueryHandler
    public List<CategoryResponseDTO> handle(
            GetAllCategoriesQuery query) {

        return categoryRepository.findAll()
                .stream()
                .map(this::toCategoryDTO)
                .toList();
    }

    @QueryHandler
    public CategoryResponseDTO handle(
            GetCategoryByIdQuery query) {

        return categoryRepository.findById(query.id())
                .map(this::toCategoryDTO)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Category not found"
                        )
                );
    }

    @QueryHandler
    public List<ProductResponseDTO> handle(
            GetAllProductsQuery query) {

        return productRepository.findAll()
                .stream()
                .map(this::toProductDTO)
                .toList();
    }

    @QueryHandler
    public ProductResponseDTO handle(
            GetProductByIdQuery query) {

        return productRepository.findById(query.id())
                .map(this::toProductDTO)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Product not found"
                        )
                );
    }

    private CategoryResponseDTO toCategoryDTO(
            Category category) {

        return new CategoryResponseDTO(
                category.getId(),
                category.getName(),
                category.getDescription()
        );
    }

    private ProductResponseDTO toProductDTO(
            Product product) {

        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getQuantity(),
                product.getStatus(),
                product.getCategoryId()
        );
    }
}
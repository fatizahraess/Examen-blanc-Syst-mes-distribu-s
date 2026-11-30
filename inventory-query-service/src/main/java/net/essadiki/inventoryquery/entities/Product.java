package net.essadiki.inventoryquery.entities;

import jakarta.persistence.*;
import net.essadiki.common.enums.ProductStatus;

@Entity
@Table(name = "products")
public class Product {

    @Id
    private String id;

    private String name;
    private double price;
    private int quantity;

    @Enumerated(EnumType.STRING)
    private ProductStatus status;

    private String categoryId;

    public Product() {
    }

    public Product(String id, String name, double price,
                   int quantity, ProductStatus status,
                   String categoryId) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.status = status;
        this.categoryId = categoryId;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public ProductStatus getStatus() {
        return status;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setStatus(ProductStatus status) {
        this.status = status;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }
}
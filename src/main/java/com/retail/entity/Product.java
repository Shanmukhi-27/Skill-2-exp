package com.retail.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {

    /*
     * ID Generation Strategy Options (uncomment one at a time to observe behavior):
     *
     * AUTO   - Hibernate picks strategy based on DB (usually sequence/table)
     * IDENTITY - DB auto-increments the PK (MySQL default)
     * SEQUENCE - Uses a DB sequence object (best for PostgreSQL/Oracle)
     */

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Change to AUTO or SEQUENCE to observe
    @Column(name = "product_id")
    private int id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "description", length = 255)
    private String description;

    @Column(name = "price", nullable = false)
    private double price;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    public Product() {}

    public Product(String name, String description, double price, int quantity) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public void setPrice(double price) { this.price = price; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    @Override
    public String toString() {
        return String.format("Product[id=%d, name=%s, price=%.2f, qty=%d]", id, name, price, quantity);
    }
}

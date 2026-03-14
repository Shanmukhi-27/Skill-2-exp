package com.retail;

import com.retail.dao.ProductDao;
import com.retail.entity.Product;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        ProductDao dao = new ProductDao();

        // INSERT multiple products
        System.out.println("\n--- INSERT ---");
        dao.save(new Product("Laptop",      "15-inch gaming laptop",  75000.00, 10));
        dao.save(new Product("Mouse",       "Wireless optical mouse",   850.00, 50));
        dao.save(new Product("Keyboard",    "Mechanical RGB keyboard",  2500.00, 30));
        dao.save(new Product("Monitor",     "27-inch 4K display",     22000.00,  8));
        dao.save(new Product("Headphones",  "Noise-cancelling ANC",    4500.00, 20));

        // READ all
        System.out.println("\n--- READ ALL ---");
        List<Product> products = dao.findAll();
        products.forEach(System.out::println);

        // READ by ID
        System.out.println("\n--- READ BY ID (id=1) ---");
        dao.findById(1);

        // UPDATE price and quantity
        System.out.println("\n--- UPDATE (id=2: new price=999, qty=45) ---");
        dao.update(2, 999.00, 45);

        // DELETE discontinued product
        System.out.println("\n--- DELETE (id=5: discontinued) ---");
        dao.delete(5);

        // Final state
        System.out.println("\n--- FINAL PRODUCT LIST ---");
        dao.findAll().forEach(System.out::println);

        HibernateUtil.shutdown();
    }
}

# Hibernate CRUD - Retail Inventory System

A Maven-based Java project demonstrating Hibernate CRUD operations for a retail product inventory.

## Project Structure

```
src/
├── main/
│   ├── java/com/retail/
│   │   ├── Main.java               # Entry point - runs all CRUD demos
│   │   ├── HibernateUtil.java      # SessionFactory singleton
│   │   ├── entity/
│   │   │   └── Product.java        # JPA entity mapped to 'products' table
│   │   └── dao/
│   │       └── ProductDao.java     # CRUD operations
│   └── resources/
│       └── hibernate.cfg.xml       # Hibernate + DB configuration
└── pom.xml
```

## Prerequisites

- Java 17+
- Maven 3.6+
- MySQL running on `localhost:3306`

## Setup

1. Start MySQL and ensure a user `root` with password `root` exists (or update `hibernate.cfg.xml`).
2. The database `retail_db` is created automatically via `createDatabaseIfNotExist=true`.
3. Build and run:

```bash
mvn compile exec:java -Dexec.mainClass="com.retail.Main"
```

## CRUD Operations Demonstrated

| Operation | Method              | Description                        |
|-----------|---------------------|------------------------------------|
| Create    | `dao.save()`        | Insert 5 products                  |
| Read      | `dao.findById()`    | Retrieve product by primary key    |
| Read All  | `dao.findAll()`     | List all products via HQL          |
| Update    | `dao.update()`      | Change price and quantity          |
| Delete    | `dao.delete()`      | Remove discontinued product by id  |

## ID Generation Strategies

In `Product.java`, change the `@GeneratedValue` strategy to observe different PK behaviors:

```java
// AUTO     - Hibernate decides (usually sequence table for MySQL)
@GeneratedValue(strategy = GenerationType.AUTO)

// IDENTITY - MySQL AUTO_INCREMENT column (default used here)
@GeneratedValue(strategy = GenerationType.IDENTITY)

// SEQUENCE - Uses a DB sequence object (ideal for PostgreSQL/Oracle)
@GeneratedValue(strategy = GenerationType.SEQUENCE)
```

| Strategy | Behavior                                      |
|----------|-----------------------------------------------|
| IDENTITY | IDs: 1, 2, 3, 4, 5 (sequential, DB-managed)  |
| AUTO     | IDs may start from a higher value (e.g., 1)  |
| SEQUENCE | IDs allocated in blocks (e.g., 1, 51, 101)   |

# Cafe Order & Stock Management System

A console-based cafe order and inventory management application built to practice modern **Java 8+ features** (`Stream API`, `Optional`, `Lambda Expressions`, and `Collections`). The codebase separates data models (`MenuItem`), business logic (`CafeService`), and console interaction (`App`) into distinct classes.
## Key Features

- **Category-Based Menu Filtering:** Filters available products by category (`İçecek`, `Tatlı`, `Yiyecek`) while automatically excluding out-of-stock items using `Stream.filter()`.
- **Safe Order Placement & Stock Control:** Validates product existence via `Optional.orElseThrow()`, prevents orders when stock is depleted, and dynamically updates table orders stored in a `HashMap`.
- **Real-Time Table Bill Calculation:** Aggregates table orders and computes total bills using `Stream.mapToDouble().sum()`.
- **Low Stock Alerts:** Identifies items below a critical stock threshold and formats warning messages via `Stream.map()`.

## Architecture & Tech Stack

- **Language:** Java (Java 8+ / 17+)
- **Core Concepts:** Stream API, Optional, Lambda Expressions, Collections Framework (`List`, `Map`), Custom Exception Handling
- **Project Structure:**
  ```text
  CafeOrderSystem/
  ├── src/
  │   ├── MenuItem.java      # Model layer representing menu products
  │   ├── CafeService.java   # Business logic, stream pipelines, and stock/order management
  │   └── App.java           # Console UI and interactive Scanner loop
  ├── .gitignore
  └── README.md
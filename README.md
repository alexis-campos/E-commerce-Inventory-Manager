# E-commerce Inventory Manager (CLI)

This project consists of a robust, console-based inventory management system developed with Modern Java. Designed as a comprehensive final project, it integrates fundamental software engineering principles such as Clean Architecture, data persistence, functional programming, and automated testing.

This engine represents the final key milestone in my intensive training plan for the transition to Spring Boot.

## Applied Technical Concepts

* Clean Architecture and Separation of Responsibilities:** Strict division of responsibilities between Data Models (`Record`), Persistence (`FileManager`), Repository (`InventoryRepository`), Business Logic (`InventoryService`, `InventoryStatisticsService`), and UI Orchestration (`Main`).

* **Data Persistence:** File I/O operations integrating the **Jackson Library** to automatically serialize and deserialize inventory status to a `.json` file.

* **Robust Error Handling:** Custom exceptions (`InvalidParameter`, `InvalidProduct`, `EmptyInventory`) to enforce strict business rules, combined with secure `Scanner` buffer management to prevent application crashes during user input.

* **Immutability (Records):** Use of `java.lang.Record` to model the `Product` entity, ensuring data integrity and thread-safe DTOs without repetitive code.

* **Declarative Programming (Flows):** Advanced use of the Java flow API (`filter`, `max`, `groupingBy`, `reduce`) to generate complex business reports without traditional loops. * **Unit Testing:** An automated test suite using **JUnit 5**, applying the AAA (Arrange, Act, Assert) pattern and `assertThrows` to validate state changes and exceptions to business rules.

## Main Features

The system provides a fully interactive command-line interface (CLI) capable of performing the following operations at runtime:

* **Statusful CRUD Operations:** Add new products, dynamically update stock levels, search by name, and delete items. All changes are instantly stored in a JSON file.

* **Business Rule Validation:** Rejects negative stock values, zero/negative prices, and efficiently handles queries for non-existent products.

* **Low Stock Alerts:** Filters and extracts products with a stock level of 5 or lower.

* **Maximum Value Identification:** Uses "Comparator" and "Optional" to reliably identify the most expensive product in the inventory. * **Inventory Profitability:** Calculates the total monetary value of the entire warehouse (Price × Stock).

* **Categorization Matrix:** Generates a "Map" that groups all existing products by their respective categories.

## Code Structure

* "Product.java": Immutable data record that defines the transaction structure (name, price, stock, category).

* "FileManager.java": Persistence engine responsible for reading and writing the "inventory.json" file using Jackson "ObjectMapper".

* "InventoryRepository.java": Data access layer that manages the in-memory list and allows saving files.

* "InventoryService.java": Main engine that validates business rules and orchestrates the data flow.

* * "InventoryStatisticsService.java": A pure, decoupled calculation service dedicated exclusively to processing data streams for reporting.

* "Main.java": The interactive CLI orchestrator.

* "InventoryServiceTest.java": The JUnit 5 test suite that validates the integrity of the business logic.

## How to run the project

1. Clone this repository.

2. Open the project in your preferred IDE (IntelliJ IDEA is recommended).

3. Ensure you have **JDK 16 or higher** installed.

4. Verify that your `pom.xml` file includes the Jackson and JUnit 5 data binding dependencies.

5. Run the `Main.java` class.

---
*Developed by Alexis Campos*
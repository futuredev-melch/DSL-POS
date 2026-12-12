# Development Standards and Coding Conventions

All developers working on DSL-POS must follow these coding conventions to maintain consistency, readability, and compatibility across the project.

## 1. Technology Stack

| Component | Technology |
|---|---|
| Programming Language | Java 25 |
| GUI Framework | Java Swing |
| GUI Navigation | JTabbedPane |
| Database | MySQL 8.4 |
| Database Management | Docker Compose |
| Database Connectivity | JDBC |
| JDBC Driver | MySQL Connector/J |
| IDE | Visual Studio Code / GitHub Codespaces |
| Version Control | Git and GitHub |

## 2. Java Naming Conventions

Follow the standard Java naming conventions.

| Element | Convention | Example |
|---|---|---|
| Package | lowercase | `model`, `dao`, `service` |
| Class | PascalCase | `Product`, `ProductDAO` |
| Interface | PascalCase | `DatabaseService` |
| Method | camelCase | `getProductById()` |
| Variable | camelCase | `productName` |
| Constant | UPPER_SNAKE_CASE | `MAX_STOCK_LEVEL` |
| Constructor | Same as class name | `Product()` |

## 3. Package Organization

All Java source files must be placed in their designated packages.

- `app` - Application entry point and startup configuration.
- `database` - Database connection and database-related configuration.
- `model` - Java classes representing database entities.
- `dao` - Data Access Objects responsible for database operations.
- `service` - Business logic, validation, and application rules.
- `gui` - Main application window and graphical interface.
- `gui.panels` - Individual application panels and tab contents.

Do not place Java source files directly inside the `src` root unless explicitly agreed upon by the team.

## 4. Class and File Naming

- Use PascalCase for Java class names.
- The Java filename must match its public class name.
- Use descriptive names that clearly identify the class's responsibility.
- Each major class should have one primary responsibility.

Examples:

- `Product.java`
- `ProductDAO.java`
- `ProductService.java`
- `ProductsPanel.java`
- `MainFrame.java`

## 5. Variables and Data Types

Use appropriate Java data types.

| Data | Recommended Java Type |
|---|---|
| IDs | `int` |
| Names and descriptions | `String` |
| Product prices | `BigDecimal` |
| Quantities | `int` |
| Active status | `boolean` |
| Dates and timestamps | `LocalDateTime` |
| Database connections | `Connection` |

Use `BigDecimal` for monetary values. Do not use `float` or `double` for product prices, totals, or payments.

## 6. Code Formatting

- Use four spaces for indentation.
- Place opening braces on the same line as class, method, and control structure declarations.
- Use meaningful variable and method names.
- Avoid unnecessarily long methods.
- Add comments when the purpose or logic is not immediately clear.
- Remove unused imports and unnecessary code.
- Avoid duplicate code when a reusable method can be created.

## 7. Object-Oriented Programming Practices

All developers must apply the principles of object-oriented programming.

- Encapsulation: Keep fields private and provide appropriate getters and setters.
- Abstraction: Separate implementation details from the classes that use them.
- Inheritance: Use inheritance only when there is a genuine parent-child relationship.
- Polymorphism: Use method overriding or interfaces when appropriate.
- Reusability: Avoid duplicating logic across multiple classes.

Do not create unnecessary classes or complicated inheritance structures.

## 8. Application Architecture

Follow the agreed layered architecture.

| Layer | Responsibility |
|---|---|
| GUI | Displays information and receives user input. |
| Service | Handles business rules and validation. |
| DAO | Executes database queries and updates. |
| Model | Represents application data and database entities. |
| Database | Provides JDBC connections to MySQL. |

Rules:

- GUI classes must not directly execute SQL queries.
- DAO classes must handle database operations.
- Service classes must handle business logic.
- Model classes must represent application data.
- Database connections must use the shared `DatabaseConnection` class.

## 9. Database and JDBC Conventions

- Use PreparedStatement for SQL queries involving input values.
- Use try-with-resources to close database resources.
- Handle SQLException properly.
- Do not hardcode database passwords in Java source files.
- Do not expose database credentials in GitHub.
- Use the existing DatabaseConnection class when connecting to MySQL.
- Keep database table and column names consistent with `database/retail_pos.sql`.

## 10. Java Swing Conventions

- Use JFrame for the main application window.
- Use JTabbedPane for primary application navigation.
- Use JPanel for individual application sections.
- Use meaningful component names.
- Keep GUI code separate from database operations.
- Use SwingUtilities.invokeLater() when launching the GUI.
- Keep the interface consistent in terms of spacing, fonts, colors, and component placement.

## 11. Git and GitHub Conventions

Each member must work on their assigned branch.

| Member | Development Branch |
|---|---|
| Member 1 | `De-La-Cerna` |
| Member 2 | `Lines` |
| Member 3 | `Salguero` |
| Integrated Project | `main` |

Commit message conventions:

- `Add:` for new functionality.
- `Update:` for modifications.
- `Fix:` for bug fixes.
- `Refactor:` for code improvements.
- `Docs:` for documentation changes.

Examples:

- `Add: Product model class`
- `Add: Main Swing application window`
- `Update: Database connection handling`
- `Fix: Product validation`
- `Docs: Update project architecture`

Rules:

1. Never commit directly to `main`.
2. Commit and push changes to your assigned branch.
3. Create a Pull Request when your task is ready.
4. Review changes before merging.
5. Synchronize your branch with the latest `main` before starting new work.
6. Do not commit `.env`, compiled output, or personal configuration files.

## 12. General Development Rules

- Follow the assigned GitHub Issue.
- Avoid modifying another member's assigned files without coordination.
- Communicate before changing shared classes or database structures.
- Test your code before committing.
- Do not push unfinished or untested code as completed work.
- Update documentation when introducing important structural changes.
- Ask the team before introducing additional libraries or frameworks.

**Goal:** Maintain a consistent, organized, reusable, and maintainable Java application throughout the development of DSL-POS.

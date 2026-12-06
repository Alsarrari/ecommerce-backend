# E-Commerce Backend

A RESTful E-Commerce Backend built with **Java and Spring Boot**.

## Technologies Used

- Java 17
- Spring Boot 4
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok
- MapStruct
- Jakarta Validation
- REST API

## Features

The project includes the following modules:

- **Category:** Manage product categories.
- **Product:** Manage products and their categories.
- **Inventory:** Manage product stock.
- **Customer:** Manage customer information.
- **Cart:** Add, update, and remove cart items.
- **Coupon:** Manage discount coupons.
- **Order:** Create and manage customer orders.
- **Payment:** Manage payment records and statuses.

## Project Architecture

The project follows a **Package by Feature** structure.

```text
com.ecommerce
│
├── category
├── product
├── inventory
├── customer
├── cart
├── coupon
├── order
├── payment
│
└── common
    ├── api
    └── exception
```

Each feature contains its own layers:

- Controller
- Service
- Repository
- Entity
- DTO
- Mapper

## Database

MySQL is used as the relational database.

Spring Data JPA and Hibernate are used for database operations and entity relationships.

## Getting Started

### Prerequisites

- Java 17 or later
- MySQL
- IntelliJ IDEA (or another Java IDE)

### Installation

1. Clone the repository:

```bash
git clone https://github.com/Alsarrari/ecommerce-backend.git
```

2. Open the project in IntelliJ IDEA.

3. Create a MySQL database.

4. Configure your database credentials in `application.properties` using environment variables.

5. Run the application.

## API

The application exposes RESTful endpoints for managing:

- Categories
- Products
- Inventory
- Customers
- Shopping Carts
- Coupons
- Orders
- Payments

## Author

**Abdulrhman Alsarrari**

GitHub: [Alsarrari](https://github.com/Alsarrari)

---

*This project was built as part of my journey toward becoming a Backend Developer.*

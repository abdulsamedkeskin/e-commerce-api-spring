# E-Commerce API

A backend REST API for an e-commerce application built with Java 21 and Spring Boot. It handles user authentication, role-based endpoint protection, product and category management.

## What It Does

- **Auth & Security:** User registration and login with JWT tokens, protecting admin routes (creating/updating products and categories) from public or standard user routes.
- **User Management:** Account registration, authentication, and user profile operations.
- **Product & Category Catalog:** Full CRUD operations for managing products and organizing them under categories.
- **Error Handling:** Global exception handler that returns consistent HTTP status codes and error messages.

## Project Structure

```text
src/main/java/.../
├── controller/   # REST endpoints
├── service/      # Business logic
├── repository/   # Spring Data JPA interfaces
├── model/        # JPA entities
├── dto/          # Request/response payloads
├── security/     # JWT filters and Spring Security config
└── exception/    # Custom exceptions and global handler

# FinCore – Account Service

The **Account Service** is a core microservice of FinCore, an advanced digital banking and financial transaction platform built using Java, Spring Boot, Spring Data JPA and PostgreSQL.

It manages customer information, addresses, bank branches, KYC verification, bank accounts and account holders. It provides REST APIs for managing these resources while maintaining data consistency through database constraints, validation, transactions and JPA features.

> **Project status:** Account Management, Customer Management, Branch Management, Address Management, KYC Management and Joint Account Support have been implemented. Security integration is planned for a later development phase.

---

## Table of Contents

1. Project Overview
2. Technology Stack
3. Features
4. Architecture
5. Project Structure
6. Modules and Functionality
7. Database Design and Entity Relationships
8. Important Spring Boot and JPA Concepts
9. Concurrency and Data Consistency
10. REST API Endpoints
11. Database Configuration
12. Running the Application
13. Error Handling
14. Security – Planned
15. Future Improvements

---

## 1. Project Overview

FinCore is designed as a modular microservices-based banking platform.

The Account Service is responsible for managing the customer and account domain.

Its primary responsibilities include:

- Customer registration and profile management.
- Customer address management.
- Bank branch management.
- KYC verification and review workflows.
- Individual and joint bank account creation.
- Account status management.
- Maintaining account-related timestamps.
- Providing account information to other services through REST APIs.

The service owns its database and does not directly access the databases of other microservices.

---

## 2. Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot 4.1.1 | Application framework |
| Spring Web | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | ORM implementation |
| PostgreSQL | Relational database |
| Jakarta Validation | Request validation |
| Lombok | Boilerplate code reduction |
| Maven | Dependency and build management |
| Spring Boot Actuator | Application health monitoring |
| IntelliJ IDEA | Development environment |
| Postman | Manual API testing |

---

## 3. Features

### Customer Management
- Create customer profiles.
- Retrieve customer information.
- Update customer details.
- Validate duplicate email addresses.
- Validate duplicate phone numbers.
- Handle customer-related exceptions.

### Address Management
- Create and manage customer addresses.
- Associate addresses with customers.
- Support different address types.
- Retrieve and update address information.

### Branch Management
- Create bank branches.
- Retrieve all branches.
- Retrieve active branches.
- Retrieve individual branch details.
- Update branch information.
- Activate or deactivate branches.
- Validate unique branch codes and IFSC codes.

### KYC Management
- Submit KYC verification requests.
- Retrieve customer KYC records.
- Retrieve individual KYC verification details.
- Review pending KYC requests.
- Approve or reject KYC requests.
- Store rejection reasons.
- Track review timestamps.
- Prevent invalid review transitions.
- Check customer ownership.

### Account Management
- Create bank accounts.
- Support individual accounts.
- Support joint accounts with multiple holders.
- Assign primary and joint account holders.
- Associate accounts with bank branches.
- Support multiple account types.
- Support multiple currencies.
- Retrieve customer accounts.
- Retrieve individual account details.
- Freeze, suspend, reactivate and close accounts.
- Prevent invalid account status transitions.

---

## 4. Architecture

The Account Service follows a layered architecture.

```text
Client / Postman
       |
       v
Controller Layer
       |
       v
Service Layer
       |
       v
Repository Layer
       |
       v
PostgreSQL Database
```

### Controller Layer

Responsible for:
- Receiving HTTP requests.
- Validating request bodies.
- Calling service methods.
- Returning appropriate HTTP responses.

### Service Layer

Contains business logic, including:
- Duplicate customer validation.
- Branch uniqueness checks.
- KYC ownership and review rules.
- Account creation and holder assignment.
- Account status transition validation.

### Repository Layer

Responsible for database operations through Spring Data JPA.

### Entity Layer

Contains JPA entities representing database tables and their relationships.

### DTO Layer

Separates API request and response structures from database entities.

### Mapper Layer

Handles conversion between entities and DTOs.

### Exception Layer

Contains custom exceptions and centralized exception handling.

---

## 5. Project Structure

```text
account-service/
│
├── src/main/java/com/ujjwal/account_service/
│   │
│   ├── config/
│   │   └── JpaConfig.java
│   │
│   ├── controller/
│   │   ├── AddressController.java
│   │   ├── BranchController.java
│   │   ├── CustomerController.java
│   │   ├── KycController.java
│   │   └── AccountController.java
│   │
│   ├── dto/
│   │   ├── request/
│   │   │   ├── AddressCreateRequest.java
│   │   │   ├── AddressUpdateRequest.java
│   │   │   ├── BranchCreateRequest.java
│   │   │   ├── BranchUpdateRequest.java
│   │   │   ├── BranchStatusUpdateRequest.java
│   │   │   ├── CustomerCreateRequest.java
│   │   │   ├── CustomerUpdateRequest.java
│   │   │   ├── KycCreateRequest.java
│   │   │   ├── KycReviewRequest.java
│   │   │   ├── AccountCreateRequest.java
│   │   │   └── AccountStatusUpdateRequest.java
│   │   │
│   │   └── response/
│   │       ├── AddressResponse.java
│   │       ├── BranchResponse.java
│   │       ├── CustomerResponse.java
│   │       ├── KycVerificationResponse.java
│   │       ├── AccountResponse.java
│   │       └── AccountHolderResponse.java
│   │
│   ├── entity/
│   │   ├── BaseEntity.java
│   │   ├── Customer.java
│   │   ├── Address.java
│   │   ├── Branch.java
│   │   ├── KycVerification.java
│   │   ├── Account.java
│   │   └── AccountHolder.java
│   │
│   ├── enums/
│   │   ├── AddressType.java
│   │   ├── AccountStatus.java
│   │   ├── AccountType.java
│   │   ├── Currency.java
│   │   ├── DocumentType.java
│   │   └── AccountHolderRole.java
│   │
│   ├── exception/
│   │   ├── ApiErrorResponse.java
│   │   ├── GlobalExceptionHandler.java
│   │   ├── AddressNotFoundException.java
│   │   ├── BranchNotFoundException.java
│   │   ├── BranchConflictException.java
│   │   ├── CustomerNotFoundException.java
│   │   ├── CustomerConflictException.java
│   │   ├── KycVerificationNotFoundException.java
│   │   ├── InvalidKycReviewException.java
│   │   ├── AccountNotFoundException.java
│   │   └── AccountConflictException.java
│   │
│   ├── mapper/
│   │   ├── AddressMapper.java
│   │   ├── BranchMapper.java
│   │   ├── CustomerMapper.java
│   │   ├── KycVerificationMapper.java
│   │   └── AccountMapper.java
│   │
│   ├── repository/
│   │   ├── AddressRepository.java
│   │   ├── BranchRepository.java
│   │   ├── CustomerRepository.java
│   │   ├── KycVerificationRepository.java
│   │   ├── AccountRepository.java
│   │   └── AccountHolderRepository.java
│   │
│   ├── service/
│   │   ├── AddressService.java
│   │   ├── BranchService.java
│   │   ├── CustomerService.java
│   │   ├── KycService.java
│   │   └── AccountService.java
│   │
│   ├── service/impl/
│   │   ├── AddressServiceImpl.java
│   │   ├── BranchServiceImpl.java
│   │   ├── CustomerServiceImpl.java
│   │   ├── KycServiceImpl.java
│   │   └── AccountServiceImpl.java
│   │
│   └── AccountServiceApplication.java
│
└── src/main/resources/
    └── application.properties
```

---

## 6. Modules and Functionality

### 6.1 Customer Management

Customer management maintains customer profile information.

Important fields include:
- First name
- Last name
- Email
- Phone number

Business rules:
- Email addresses must be unique.
- Phone numbers must be unique.
- Duplicate customer information is rejected.
- Updating a customer checks uniqueness while excluding the customer's own ID.

The repository uses Spring Data JPA derived query methods to check duplicate values.

### 6.2 Address Management

Address records belong to customers.

The Address entity maintains a many-to-one relationship with Customer.

A customer can have multiple addresses, while each address belongs to one customer.

Address types are represented through the `AddressType` enum.

### 6.3 Branch Management

Branch records contain:
- Branch code
- Branch name
- IFSC code
- Address
- City
- State
- Country
- Pincode
- Phone number
- Email
- Active status

Important business rules:
- Branch code must be unique.
- IFSC code must be unique.
- Existing branches can be activated or deactivated.
- Inactive branches can be excluded from active branch listings.

### 6.4 KYC Management

KYC is responsible for managing customer identity verification requests.

Supported document types:
- PAN
- Aadhaar
- Passport
- Driving Licence
- Voter ID

KYC statuses:
- PENDING
- VERIFIED
- REJECTED

Important business rules:
- KYC requests belong to customers.
- Customers can retrieve only their own KYC records through ownership checks.
- Only pending KYC requests can be reviewed.
- Rejected KYC requests require a rejection reason.
- Review timestamps are recorded.
- Optimistic locking prevents concurrent updates from silently overwriting one another.

**Security limitation:** The reviewer authorization boundary is not yet protected by Spring Security. It will be implemented during the security phase.

### 6.5 Account Management

Account management is responsible for creating and managing bank accounts.

Supported account types:
- SAVING
- CURRENT
- SALARY
- MERCHANT

Supported currencies:
- INR
- USD
- EUR
- GBP

Supported statuses:
- ACTIVE
- FROZEN
- SUSPENDED
- CLOSED

Important business rules:
- Account numbers must be unique.
- Accounts must be associated with an existing branch.
- Account creation validates customer eligibility, including KYC.
- Accounts support primary and joint holders.
- Account status changes follow predefined transition rules.
- Closed accounts cannot be reactivated through the normal status update workflow.

Permanent account deletion is not supported. Account closure preserves records for financial history and auditing.

### 6.6 Joint Account Support

The Account Service supports multiple account holders through the separate `AccountHolder` entity.

Supported holder roles:
- PRIMARY
- JOINT

Business rules:
- Every account must have exactly one primary holder.
- An account can have multiple joint holders.
- The same customer cannot be added twice to the same account.
- All account holders must satisfy the required KYC eligibility rules.
- Account creation and holder creation happen within one transaction.

This design avoids directly maintaining a single customer relationship inside Account when multiple holders are supported.

---

## 7. Database Design and Entity Relationships

The main entities are:

- Customer
- Address
- Branch
- KycVerification
- Account
- AccountHolder

### Customer and Address

Relationship: One-to-Many

One customer can have multiple addresses.

```text
Customer
   |
   | 1
   |
   | N
Address
```

### Customer and KYC Verification

Relationship: One-to-Many

One customer can have multiple KYC verification records.

```text
Customer
   |
   | 1
   |
   | N
KycVerification
```

### Customer and Account

This relationship is implemented through AccountHolder.

```text
Customer
   |
   | 1
   |
   | N
AccountHolder
   |
   | N
   |
   | 1
Account
```

This creates a many-to-many relationship between Customer and Account through the AccountHolder entity.

The AccountHolder entity stores the role of each holder.

### Branch and Account

Relationship: One-to-Many

One branch can have multiple bank accounts.

Each account belongs to one branch.

---

## 8. Important Spring Boot and JPA Concepts

### 8.1 Layered Architecture

The application separates controllers, services, repositories, entities, DTOs and mappers.

This improves maintainability and keeps business logic out of controllers.

### 8.2 DTO Pattern

DTOs are used for API communication rather than exposing JPA entities directly.

Benefits:
- Prevents direct exposure of database structure.
- Allows request validation.
- Controls which fields are returned.
- Reduces accidental modification of entity fields.

### 8.3 Jakarta Bean Validation

Request DTOs use validation annotations such as:

- `@NotBlank`
- `@NotNull`
- `@Email`
- `@Positive`
- `@Size`

These validate incoming API data before business logic executes.

### 8.4 JPA Relationships

The project uses:
- `@OneToMany`
- `@ManyToOne`
- `@JoinColumn`
- `mappedBy`
- `FetchType.LAZY`

Lazy fetching helps avoid loading related records unnecessarily.

### 8.5 Transaction Management

Service methods use `@Transactional` where multiple database operations must succeed or fail together.

For example, account creation and the creation of its primary and joint holder records must be treated as one transaction.

### 8.6 EntityGraph

Spring Data JPA's `@EntityGraph` is used in AccountRepository to fetch related account holders, their customers and the branch when account information is retrieved.

This allows the required associations to be fetched as part of the query rather than triggering unnecessary additional queries during DTO mapping.

It also helps control lazy-loading behavior while keeping entity associations lazy by default.

### 8.7 JPA Auditing

A shared `BaseEntity` provides timestamp fields:

- `createdAt`
- `updatedAt`

It uses:
- `@MappedSuperclass`
- `@EntityListeners(AuditingEntityListener.class)`
- `@CreatedDate`
- `@LastModifiedDate`

`JpaConfig` enables auditing through `@EnableJpaAuditing`.

This automatically maintains creation and update timestamps.

---

## 9. Concurrency and Data Consistency

Financial applications must handle concurrent updates carefully.

### 9.1 Optimistic Locking

The KYC verification entity uses:

```java
@Version
private Long version;
```

Hibernate uses this version field to detect conflicting updates.

Example:

1. Two operations retrieve the same KYC record.
2. Both initially read version 0.
3. The first operation updates the record and increments the version.
4. The second operation attempts to update using the older version.
5. Hibernate detects the conflict instead of silently overwriting the first update.

The application handles optimistic-locking conflicts through an appropriate HTTP conflict response.

### 9.2 Pessimistic Locking

Pessimistic locking is **not currently implemented in Account Service**.

It is relevant to future financial operations where concurrent transactions may attempt to modify the same account balance.

The locking strategy and transaction boundaries will be designed alongside Ledger Service and the financial transaction workflow.

### 9.3 Database Constraints

The project also uses database constraints to maintain data integrity, including:
- Unique customer email.
- Unique customer phone number.
- Unique branch code.
- Unique IFSC code.
- Unique account number.
- Unique account/customer combination in AccountHolder.

Application-level validation and database constraints complement one another.

---

## 10. REST API Endpoints

The following are the currently implemented endpoint patterns.

### Branch Management

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/branches` | Create branch |
| GET | `/api/branches` | Retrieve all branches |
| GET | `/api/branches/active` | Retrieve active branches |
| GET | `/api/branches/{branchId}` | Retrieve branch |
| PUT | `/api/branches/{branchId}` | Update branch |
| PATCH | `/api/branches/{branchId}/status` | Update branch status |

### KYC Management

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/customers/{customerId}/kyc-verifications` | Submit KYC |
| GET | `/api/customers/{customerId}/kyc-verifications` | Retrieve customer KYC records |
| GET | `/api/customers/{customerId}/kyc-verifications/{id}` | Retrieve a KYC record |
| PATCH | `/api/customers/{customerId}/kyc-verifications/{id}/review` | Review KYC |

### Account Management

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/accounts` | Create account |
| GET | `/api/accounts/customer/{customerId}` | Retrieve customer accounts |
| GET | `/api/accounts/{accountId}` | Retrieve account |
| PATCH | `/api/accounts/{accountId}/status` | Update account status |

Customer and Address Management endpoints are also implemented in their respective controllers. Refer to the controller classes for their exact request mappings.

---

## 11. Database Configuration

The service uses PostgreSQL.

Create the database:

```sql
CREATE DATABASE fincore_account;
```

Example `application.properties` configuration:

```properties
spring.application.name=account-service

server.port=8080

spring.datasource.url=jdbc:postgresql://localhost:5432/fincore_account
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD:}
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.open-in-view=false

management.endpoints.web.exposure.include=health,info
```

Set the database credentials through environment variables before starting the application.

**Note:** `ddl-auto=update` is suitable for development, but production deployments should use controlled database migrations.

---

## 12. Running the Application

### Prerequisites

- Java 21
- PostgreSQL
- Git
- IntelliJ IDEA or another Java IDE

### Clone the Repository

```bash
git clone https://github.com/ujjwal-0414/FinCore-Banking-Platform.git
```

Navigate to the Account Service directory:

```bash
cd FinCore-Banking-Platform/account-service
```

### Compile

Windows:

```powershell
.\mvnw.cmd clean compile
```

### Run

```powershell
.\mvnw.cmd spring-boot:run
```

The Account Service runs on:

```text
http://localhost:8080
```

### Health Check

```text
http://localhost:8080/actuator/health
```

---

## 13. Error Handling

The project uses custom exceptions and a centralized `GlobalExceptionHandler`.

Examples of handled scenarios include:

- Customer not found.
- Duplicate customer email or phone number.
- Branch not found.
- Duplicate branch code or IFSC.
- Account not found.
- Duplicate account number.
- Invalid KYC review.
- KYC verification not found.
- Optimistic locking conflicts.
- Invalid request data.

Appropriate HTTP responses are returned instead of exposing internal exception details.

Common response categories include:

| HTTP Status | Meaning |
|---|---|
| 400 | Invalid request |
| 404 | Resource not found |
| 409 | Business conflict or concurrent modification |
| 500 | Unexpected server error |

---

## 14. Security – Planned

Spring Security and JWT authentication are not yet integrated into the Account Service.

Security will be introduced through the dedicated Auth Service as part of the FinCore security architecture.

Planned features:

- Customer registration and authentication.
- Password hashing.
- JWT generation and validation.
- Role-based access control.
- CUSTOMER, ADMIN and OPERATIONS roles.
- Customer ownership checks.
- Authorized KYC review.
- Protection of account management endpoints.
- Trusted service-to-service communication.

Each microservice will validate authentication and enforce its own authorization rules.

The Account Service will continue to own account-related business rules and customer data even after centralized authentication is introduced.

**Security status:** Planned – not yet implemented.

---

## 15. Future Improvements

Planned improvements for the Account Service include:

- Integrate JWT authentication.
- Implement role-based authorization.
- Restrict KYC review to authorized operations users.
- Enforce customer ownership for account retrieval and updates.
- Introduce auditor identity fields such as `createdBy` and `lastModifiedBy`.
- Implement controlled database migrations.
- Integrate account eligibility checks with Payment Service.
- Coordinate balance-changing operations with Ledger Service.
- Introduce appropriate concurrency control for financial operations.
- Add account closure validation after Ledger integration.
- Improve API documentation and operational monitoring.

---

## 16. Important Design Principles

The Account Service follows these principles:

1. Each microservice owns its database.
2. Entities are not shared directly between microservices.
3. DTOs are used for API communication.
4. Business rules are implemented in the service layer.
5. Database constraints protect data integrity.
6. JPA auditing maintains timestamps.
7. Optimistic locking protects KYC updates against conflicting writes.
8. EntityGraph controls the fetching of required relationships.
9. Account records are closed rather than permanently deleted.
10. Financial transaction records and ledger responsibilities belong to Ledger Service.

---

## Repository

**FinCore – Advanced Digital Banking & Financial Transaction Platform**

GitHub: https://github.com/ujjwal-0414/FinCore-Banking-Platform

**Account Service:** Customer, Branch, KYC, Address and Account Management.
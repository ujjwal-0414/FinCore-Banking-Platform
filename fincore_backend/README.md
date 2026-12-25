\# FinCore Backend



This directory contains the backend microservices of the FinCore Digital Banking Platform.



Each service is an independent Spring Boot application with its own Maven configuration and PostgreSQL database.



\## Technology Stack



\- Java 21

\- Spring Boot 4.1.1

\- Spring Data JPA

\- Hibernate

\- PostgreSQL

\- Maven

\- Jakarta Validation

\- REST APIs



\## Backend Services



\### 1. Account Service



\*\*Port:\*\* `8080`



\*\*Database:\*\* `fincore\\\_account`



Responsible for customer and banking account management.



Implemented modules:



\- Customer Management

\- Address Management

\- Branch Management

\- KYC Verification

\- Bank Account Management

\- Joint Account Support

\- Centralized Exception Handling

\- JPA Auditing



To run:



```powershell

cd account-service

.\\\\mvnw.cmd spring-boot:run

```



\### 2. Payment Service



\*\*Port:\*\* `8081`



\*\*Database:\*\* `fincore\\\_payment`



Provides the foundation for payment and merchant management.



Current implementation includes:



\- Payment Entity

\- Merchant Entity

\- Payment Status and Type enums

\- Merchant-related enums

\- JPA configuration



Planned functionality:



\- Internal account-to-account payment workflows

\- Simulated merchant payments

\- Payment lifecycle management



To run:



```powershell

cd payment-service

.\\\\mvnw.cmd spring-boot:run

```



\## Database Configuration



Each service uses a separate PostgreSQL database.



Configure the following environment variables before running the applications:



```text

DB\\\_USERNAME=your\\\_postgres\\\_username

DB\\\_PASSWORD=your\\\_postgres\\\_password

```



Database configuration is maintained separately in each service's `application.properties`.



\## Architecture Principles



\- Independent microservices

\- Database ownership per service

\- Layered architecture

\- REST-based communication

\- DTO-based API contracts

\- Centralized exception handling within services

\- Transaction management using Spring



\## Planned Backend Services



| Service | Responsibility |

|---|---|

| Ledger Service | Financial ledger and balance tracking |

| Auth Service | Authentication and authorization |

| Fraud Service | Fraud detection and risk analysis |

| AI Assistant Service | AI-powered banking assistance |



These services will be added as development progresses.

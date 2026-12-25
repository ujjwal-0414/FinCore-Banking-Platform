\# Payment Service



The Payment Service is a Spring Boot microservice within the FinCore Digital Banking Platform.



It is responsible for managing payment requests, payment lifecycle information, and merchant-related operations.



\## Technology Stack



\- Java 21

\- Spring Boot 4.1.1

\- Spring Data JPA

\- Hibernate

\- PostgreSQL

\- Maven

\- Lombok



\## Service Configuration



| Property | Value |

|---|---|

| Service Name | payment-service |

| Port | 8081 |

| Database | fincore\_payment |

| Build Tool | Maven |



\## Current Implementation



The initial foundation of the Payment Service includes:



\- Payment entity

\- Merchant entity

\- BaseEntity with JPA auditing

\- Payment status enum

\- Payment type enum

\- Currency enum

\- Merchant category enum

\- Merchant status enum

\- JPA configuration

\- Payment and Merchant repositories



\## Planned Features



\- Payment initiation and lifecycle management

\- Internal account-to-account payment workflows

\- Simulated merchant payments

\- Payment status tracking

\- Integration with Account Service for account verification

\- Integration with Ledger Service for financial record processing



\## Payment Lifecycle



The planned payment lifecycle is:



`INITIATED → PROCESSING → SUCCESS / FAILED`



A payment may also be cancelled where the business rules permit it.



\## Important Scope



The initial version supports simulated payment processing only.



\- No real money movement.

\- No real payment gateway integration.

\- No direct balance modification by Payment Service.

\- Financial balance changes and authoritative financial records will be owned by Ledger Service.



\## Database Configuration



The service uses PostgreSQL.



Configure these environment variables:



```text

DB\\\_USERNAME=your\\\_postgres\\\_username

DB\\\_PASSWORD=your\\\_postgres\\\_password

```



Database settings are maintained in `src/main/resources/application.properties`.



\## Running the Service



From the repository root:



```powershell

cd fincore\\\_backend/payment-service

.\\\\mvnw.cmd spring-boot:run

```



The service will start on port `8081`.



\## Development Status



The Payment Service foundation is implemented. Business workflows, REST APIs, validation, and service-layer functionality will be developed incrementally.

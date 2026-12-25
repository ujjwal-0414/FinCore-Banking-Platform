\# FinCore — Digital Banking \& Financial Transaction Platform



FinCore is a backend-focused digital banking platform built using Java and Spring Boot. The project follows a microservices-oriented architecture and aims to demonstrate real-world banking workflows, secure account management, and financial transaction processing.



\## Technology Stack



\- \*\*Language:\*\* Java 21

\- \*\*Framework:\*\* Spring Boot 4.1.1

\- \*\*Database:\*\* PostgreSQL

\- \*\*ORM:\*\* Spring Data JPA / Hibernate

\- \*\*Build Tool:\*\* Maven

\- \*\*API:\*\* RESTful APIs

\- \*\*Frontend (planned):\*\* React + Vite



\## Architecture



FinCore is being developed as a collection of independently deployable services.



| Service | Responsibility | Status |

|---|---|---|

| Account Service | Customer, address, branch, KYC and account management | Implemented |

| Payment Service | Payment and merchant management foundation | In progress |

| Ledger Service | Financial ledger and balance tracking | Planned |

| Auth Service | Authentication and authorization | Planned |

| Fraud Service | Fraud detection and risk analysis | Planned |

| AI Assistant Service | AI-powered banking assistance | Planned |

| Frontend | Banking user interface | Planned |



\## Repository Structure



```text

FinCore-Banking-Platform/

├── fincore\\\_frontend/

├── fincore\\\_backend/

│   ├── account-service/

│   ├── payment-service/

│   ├── ledger-service/

│   ├── auth-service/

│   ├── fraud-service/

│   ├── ai-assistant-service/

│   └── README.md

├── .gitignore

└── README.md

```



\## Current Features



\### Account Service

\- Customer management

\- Address management

\- Branch management

\- KYC verification management

\- Bank account creation and status management

\- Joint account support

\- Request validation and centralized exception handling

\- JPA auditing



\### Payment Service

\- Initial payment domain model

\- Merchant and payment entities

\- Payment status and type definitions



\## Planned Features



\- Internal account-to-account payment workflows

\- Simulated merchant payments

\- Dedicated financial ledger

\- JWT-based authentication and role-based authorization

\- Fraud detection

\- AI-powered banking assistant using Spring AI and Ollama

\- React-based frontend



\*\*Note:\*\* Payment processing in the initial version will be simulated. The platform will not move real money or integrate with real payment gateways.



\## Running the Backend



Each backend service is an independent Maven project.



Account Service:



```powershell

cd fincore\\\_backend/account-service

.\\\\mvnw.cmd spring-boot:run

```



Payment Service:



```powershell

cd fincore\\\_backend/payment-service

.\\\\mvnw.cmd spring-boot:run

```



Configure PostgreSQL databases and the required environment variables before starting the services.



\## Project Goals



\- Apply clean layered architecture.

\- Build independently manageable backend services.

\- Implement reliable financial transaction workflows.

\- Follow secure API and database design practices.

\- Understand real-world backend engineering through incremental development.



\## Project Status



FinCore is actively under development. Features and architecture will evolve as additional services are implemented.

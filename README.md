# 🎓 ProjetSOA - University Microservices Platform

A comprehensive Service-Oriented Architecture (SOA) project demonstrating a university management system built with multiple microservices using different technologies.

## 📋 Table of Contents

- [Architecture Overview](#-architecture-overview)
- [Services](#-services)
- [Tech Stack](#-tech-stack)
- [Prerequisites](#-prerequisites)
- [Quick Start with Docker](#-quick-start-with-docker)
- [Manual Setup](#-manual-setup)
- [API Endpoints](#-api-endpoints)
- [Project Structure](#-project-structure)
- [Contributing](#-contributing)

## 🏗 Architecture Overview

```
┌─────────────────────────────────────────────────────────────────┐
│                        API Gateway (8080)                        │
│                     Spring Cloud Gateway                         │
└─────────────────────────────────────────────────────────────────┘
                                  │
        ┌─────────────┬──────────┼──────────┬─────────────┐
        ▼             ▼          ▼          ▼             ▼
┌──────────────┐ ┌──────────┐ ┌──────────┐ ┌──────────┐ ┌──────────┐
│ Auth Service │ │ Student  │ │  Grade   │ │  Course  │ │ Billing  │
│   (8081)     │ │ Service  │ │ Service  │ │ Service  │ │ Service  │
│ Spring Boot  │ │  (3001)  │ │  (8002)  │ │  (8082)  │ │  (8083)  │
│    + JWT     │ │ Node.js  │ │ FastAPI  │ │JAX-WS/SOAP│ │.NET/SOAP │
└──────┬───────┘ └────┬─────┘ └────┬─────┘ └──────────┘ └──────────┘
       │              │            │
       ▼              ▼            ▼
┌──────────────┐ ┌──────────┐ ┌──────────┐
│  PostgreSQL  │ │ MongoDB  │ │  SQLite  │
└──────────────┘ └──────────┘ └──────────┘
```

## 🔧 Services

| Service | Technology | Port | Description |
|---------|------------|------|-------------|
| **API Gateway** | Java/Spring Cloud Gateway | 8080 | Central entry point, routing, JWT validation |
| **Auth Service** | Java/Spring Boot + Spring Security | 8081 | User authentication, JWT token generation |
| **Student Service** | Node.js/Express + Mongoose | 3001 | Student CRUD operations |
| **Grade Service** | Python/FastAPI + SQLModel | 8002 | Grade management REST API |
| **Course Service** | Java/JAX-WS | 8082 | Course catalog SOAP web service |
| **Billing Service** | .NET/SoapCore | 8083 | Billing operations SOAP web service |

## 🛠 Tech Stack

- **Languages**: Java 17, Python 3.11, Node.js 18, C# (.NET)
- **Frameworks**: Spring Boot 3.1, FastAPI, Express.js, ASP.NET Core
- **Databases**: PostgreSQL 15, MongoDB 6, SQLite
- **Containerization**: Docker, Docker Compose
- **Authentication**: JWT (JSON Web Tokens)
- **API Styles**: REST, SOAP

## 📦 Prerequisites

### For Docker (Recommended)
- [Docker Desktop](https://www.docker.com/products/docker-desktop/) with Docker Compose

### For Manual Setup
- Java 17 (JDK)
- Node.js 18+
- Python 3.11+
- .NET SDK 7.0+
- PostgreSQL 15
- MongoDB 6
- Maven 3.9+

## 🚀 Quick Start with Docker

The easiest way to run the entire platform:

```bash
# Clone the repository
git clone https://github.com/Neder-h/ProjetSOA.git
cd ProjetSOA

# Start all services
cd docker
docker compose up --build

# Or run in detached mode
docker compose up -d --build
```

**Services will be available at:**
- API Gateway: http://localhost:8080
- Auth Service: http://localhost:8081
- Student Service: http://localhost:3001
- Grade Service: http://localhost:8002
- Course Service: http://localhost:8082 (SOAP)
- Billing Service: http://localhost:8083 (SOAP)

**Stop all services:**
```bash
docker compose down
```

## 🔨 Manual Setup

### 1. Auth Service (Java/Spring Boot)

```bash
cd services/auth-service

# Build
mvn clean package -DskipTests

# Run (requires PostgreSQL on localhost:5432)
java -jar target/auth-service-0.0.1-SNAPSHOT.jar
```

### 2. API Gateway (Java/Spring Cloud Gateway)

```bash
cd services/api-gateway

# Build
mvn clean package -DskipTests

# Run
java -jar target/api-gateway-0.0.1-SNAPSHOT.jar
```

### 3. Student Service (Node.js)

```bash
cd services/student-service

# Install dependencies
npm install

# Configure environment
cp .env.example .env
# Edit .env with your MongoDB connection string

# Run
npm start
```

### 4. Grade Service (Python/FastAPI)

```bash
cd services/grade-service

# Create virtual environment
python -m venv venv
source venv/bin/activate  # On Windows: venv\Scripts\activate

# Install dependencies
pip install -r requirements.txt

# Run
uvicorn app.main:app --host 0.0.0.0 --port 8002
```

### 5. Course Service (Java/SOAP)

```bash
cd services/course-service

# Build
mvn clean package -DskipTests

# Run
java -jar target/course-service-1.0.0-shaded.jar
```

### 6. Billing Service (.NET/SOAP)

```bash
cd services/billing-service

# Build
dotnet build

# Run
dotnet run
```

## 📡 API Endpoints

### Auth Service (REST)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register new user |
| POST | `/api/auth/login` | Login and get JWT token |
| GET | `/api/auth/me` | Get current user info |

### Student Service (REST)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/students` | List all students |
| GET | `/students/:id` | Get student by ID |
| POST | `/students` | Create new student |
| PUT | `/students/:id` | Update student |
| DELETE | `/students/:id` | Delete student |

### Grade Service (REST)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/grades` | List all grades |
| GET | `/grades/{id}` | Get grade by ID |
| POST | `/grades` | Create new grade |
| PUT | `/grades/{id}` | Update grade |
| DELETE | `/grades/{id}` | Delete grade |
| GET | `/health` | Health check |

### Course Service (SOAP)
- **WSDL**: `http://localhost:8082/course-service?wsdl`
- Operations: `getCourse`, `getAllCourses`, `createCourse`

### Billing Service (SOAP)
- **Endpoint**: `http://localhost:8083/BillingService.svc`
- Operations: `CreateInvoice`, `GetInvoice`, `ProcessPayment`

## 📁 Project Structure

```
ProjetSOA/
├── docker/
│   ├── docker-compose.yml      # Docker Compose orchestration
│   └── Dockerfiles/            # Individual service Dockerfiles
├── services/
│   ├── api-gateway/            # Spring Cloud Gateway
│   ├── auth-service/           # Spring Boot Auth + JWT
│   ├── student-service/        # Node.js/Express
│   ├── grade-service/          # Python/FastAPI
│   ├── course-service/         # Java/JAX-WS SOAP
│   └── billing-service/        # .NET/SoapCore
├── .gitignore
├── README.md
└── BUILD-STATUS.md             # Detailed build notes
```

## 🔐 Environment Variables

### Docker Compose (Pre-configured)
All environment variables are pre-configured in `docker/docker-compose.yml`.

### Manual Setup
Create `.env` files in respective service directories based on `.env.example` templates.

**Key variables:**
- `JWT_SECRET` - Secret key for JWT signing (use same across services)
- `DATABASE_URL` - Database connection string
- `MONGO_URI` - MongoDB connection string

## 🧪 Health Checks

```bash
# API Gateway
curl http://localhost:8080/actuator/health

# Auth Service
curl http://localhost:8081/actuator/health

# Grade Service
curl http://localhost:8002/health

# Student Service
curl http://localhost:3001/health
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is part of an academic SOA course project.

---

**Last Updated:** November 2025

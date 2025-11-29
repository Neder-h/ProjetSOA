# ProjetSOA - Build Status & Running Instructions

## ✅ Build Status (November 28, 2025)

### Successfully Built Services

#### 1. **Auth Service** (Java/Spring Boot)
- **Status**: ✅ BUILD SUCCESS
- **Location**: `services/auth-service/`
- **JAR**: `target/auth-service-0.0.1-SNAPSHOT.jar`
- **Port**: 8081
- **Java Version**: 17
- **Dependencies**:
  - PostgreSQL database on `localhost:5432`
  - Database name: `auth_db`
  - Username: `postgres`
  - Password: `secret`

#### 2. **API Gateway** (Java/Spring Cloud Gateway)
- **Status**: ✅ BUILD SUCCESS
- **Location**: `services/api-gateway/`
- **JAR**: `target/api-gateway-0.0.1-SNAPSHOT.jar`
- **Port**: 8080
- **Java Version**: 17
- **Dependencies**: None (standalone)

#### 3. **Course Service** (Java/SOAP)
- **Status**: ✅ BUILD SUCCESS (shaded artifact at `target/course-service-1.0.0-shaded.jar`)
- **Location**: `services/course-service/`
- **Port**: TBD
- **Java Version**: 17

#### 4. **Student Service** (Node.js/Express)
- **Status**: ✅ npm dependencies installed (`npm install` already run)
- **Location**: `services/student-service/`
- **Port**: 3000
- **Database**: MongoDB (check `.env` for connection string)

#### 5. **Grade Service** (Python/FastAPI)
- **Status**: ✅ Python packages installed (FastAPI, Uvicorn, SQLModel, python-jose)
- **Location**: `services/grade-service/`
- **Port**: 8002 (configurable via `PORT` env var)
- **Database**: SQLite file (`grades.db`)

#### 6. **Billing Service** (.NET/SOAP)
- **Status**: ✅ `dotnet build` succeeds (net7.0) with warnings about the EOL framework and SoapCore 1.1.0.2 being resolved
- **Location**: `services/billing-service/`
- **Port**: 8083
- **Endpoint**: `/BillingService.svc`

### Services Pending Runtime Verification
- **None**: All services now have either build artifacts or required dependencies installed; start them once their backing databases are configured.

---

## 🚀 Running Instructions

### Prerequisites
1. **Java 17** installed and `JAVA_HOME` configured
2. **PostgreSQL** running on port 5432 with database `auth_db`
3. **Node.js** and npm (for the student service)
4. **Python 3.x** and pip (for the grade service)
5. **.NET SDK** (for the billing service)

### Start Services in Order

#### 1. Start Auth Service
```powershell
cd d:\ProjetSOA\services\auth-service
& 'C:\Program Files\Java\jdk-17\bin\java.exe' -jar target\auth-service-0.0.1-SNAPSHOT.jar
```
**Verify**: `http://localhost:8081/actuator/health`

#### 2. Start API Gateway
```powershell
cd d:\ProjetSOA\services\api-gateway
& 'C:\Program Files\Java\jdk-17\bin\java.exe' -jar target\api-gateway-0.0.1-SNAPSHOT.jar
```
**Verify**: `http://localhost:8080/actuator/health`

#### 3. Start Student Service (Node.js)
```powershell
cd d:\ProjetSOA\services\student-service
npm start
```

#### 4. Start Grade Service (Python)
```powershell
cd d:\ProjetSOA\services\grade-service
uvicorn app.main.app:app --host 0.0.0.0 --port 8002
```

#### 5. Start Billing Service (.NET/SOAP)
```powershell
cd d:\ProjetSOA\services\billing-service
dotnet run
```

---

## 🗄️ Database Setup

### PostgreSQL for Auth Service
```sql
-- Create database
CREATE DATABASE auth_db;

-- Create user (if not exists)
CREATE USER postgres WITH PASSWORD 'secret';

-- Grant privileges
GRANT ALL PRIVILEGES ON DATABASE auth_db TO postgres;
```

### MongoDB for Student Service
Check `services/student-service/.env` for the MongoDB connection string.

### SQLite for Grade Service
The grade service uses `sqlite:///./grades.db` by default (see `.env`). No external database server required.

---

## 🔧 Build Commands

### Rebuild Auth Service
```powershell
$env:JAVA_HOME='C:\Program Files\Java\jdk-17'
$env:PATH="$env:JAVA_HOME\bin;$env:PATH"
cd d:\ProjetSOA\services\auth-service
mvn clean package -DskipTests
```

### Rebuild API Gateway
```powershell
$env:JAVA_HOME='C:\Program Files\Java\jdk-17'
$env:PATH="$env:JAVA_HOME\bin;$env:PATH"
cd d:\ProjetSOA\services\api-gateway
mvn clean package -DskipTests
```

### Reinstall Node Dependencies (if needed)
```powershell
cd d:\ProjetSOA\services\student-service
npm install
```

### Install/Update Python Dependencies (once pip is available)
```powershell
cd d:\ProjetSOA\services\grade-service
python -m pip install fastapi uvicorn sqlmodel python-jose[cryptography]
```

### Rebuild Billing Service
```powershell
cd d:\ProjetSOA\services\billing-service
dotnet build
```

---

## 📝 Notes

- **Java Version**: All Java services target **Java 17** (Spring Boot 3.1.5 + Spring Cloud 2023.0.3 require Java 17+).
- **Lombok-Free Auth Service**: Lombok annotations were removed in favor of explicit POJOs to avoid Java 25 incompatibilities; the controller now uses manual constructors and setters.
- **Billing Service Warnings**: `dotnet build` emits warnings about net7.0 being out of support and about SoapCore falling back to version 1.1.0.2; the build still succeeds and produces `bin/Debug/net7.0/BillingService.dll`.
- **Grade Service**: Runs with Uvicorn/FastAPI and uses a local SQLite DB (`grades.db`), which is created on startup via SQLModel.

---

## 🔍 Quick Health Checks

```powershell
# Auth Service
curl http://localhost:8081/actuator/health

# API Gateway
curl http://localhost:8080/actuator/health

# Grade Service
curl http://localhost:8002/health

# Billing Service
curl http://localhost:8083/health
```

---

Last Updated: November 28, 2025

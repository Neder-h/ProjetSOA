# Billing Service

This is an ASP.NET Core SOAP microservice that exposes the billing workflow for the university system.

## Features

- SOAP endpoint powered by [SoapCore](https://github.com/DigDes/SoapCore) at `/BillingService.svc` with a WSDL available at `?wsdl`.
- In-memory management of invoices and payments via `BillingService.Services.BillingService` (seeded samples + runtime updates).
- Health-check endpoint at `/health` returning a simple JSON payload.

## Build & Run

```bash
dotnet build
dotnet run
```

You can also specify the URL directly when running:

```bash
dotnet run --urls=http://localhost:8083
```

## Usage

- Access the WSDL at `http://localhost:8083/BillingService.svc?wsdl` to generate client proxies.
- Interact with the SOAP operations defined in `IBillingService` (create invoices, pay invoices, query status).
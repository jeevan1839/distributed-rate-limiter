# Distributed Rate Limiter

A Spring Boot API for tenant-aware rate limiting. The current adapter is in-memory for local development, while the domain is intentionally written behind a bucket store port so Redis/DynamoDB can be added without changing the limiter algorithm.

## What This Demonstrates

- Concurrency-safe token bucket implementation.
- Policy-driven design for different tenants and routes.
- Ports and adapters for replacing storage.
- Deterministic tests using an injectable clock.

## Run

```powershell
mvn spring-boot:run
```

## Example Request

```http
POST /limits/check
Content-Type: application/json

{
  "tenantId": "gold",
  "route": "/checkout",
  "cost": 1
}
```


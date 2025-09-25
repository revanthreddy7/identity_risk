# Phone-Centric Identity Risk Scoring Microservice

A student-friendly, working Spring Boot service that tokenizes phone numbers with HMAC-SHA256
and computes a simple, explainable risk score using recent velocity. Runs locally with
PostgreSQL, Redis, and Kafka via docker-compose.

## Quick start

```bash
# 1) Start infra
docker compose up -d

# 2) Build & run the app
./mvnw spring-boot:run     # or: mvn spring-boot:run

# 3) Try the API
curl -X POST localhost:8080/risk/score -H "content-type: application/json" -d '{
  "phoneNumber": "+1 415 555 1212",
  "deviceId": "dev_abc",
  "ip": "1.2.3.4"
}'
```

OpenAPI docs: http://localhost:8080/swagger-ui/index.html  
GraphQL: POST http://localhost:8080/graphql

## Services

- **Postgres**: localhost:5432 (db: `identity`, user/pass: `identity`)
- **Redis**: localhost:6379
- **Kafka**: localhost:29092 (topic `risk_scored`)

Flyway auto-migrates the DB on startup (see `src/main/resources/db/migration`).

## What it does

- Tokenizes phone numbers via HMAC-SHA256 (no raw PII stored)
- Computes risk from simple velocity windows (5m, 1h) + NEW_TOKEN indicator
- Persists scores to Postgres, caches hot stuff in Redis (hooks prepared)
- Publishes a JSON message to Kafka topic `risk_scored`

## Notes

- Keep `HMAC_SECRET` secret for real environments
- This is intentionally simple and explainable (great for interviews and demos)

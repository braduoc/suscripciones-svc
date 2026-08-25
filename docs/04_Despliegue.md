# Suscripciones — Despliegue y operación

## Requisitos

Java 21, Maven 3.9+, Docker (opcional).

## Ejecución local

```bash
mvn spring-boot:run
```

API: http://localhost:8080/api/suscripciones

## Docker

```bash
docker build -t duoc/jv0101-streamverse-suscripciones:1.0.0 .
docker compose up --build
```

## Variables de entorno

| Variable | Descripción |
|---|---|
| `PORT` | Puerto HTTP (8080) |
| `PAYMENT_GATEWAY_URL` | Pasarela tokenizada (prod, sin PAN) |
| `EVENT_BUS_NAME` | EventBridge |

## Despliegue AWS (objetivo)

ECS Fargate + Aurora Serverless + API Gateway + Cognito.

Health check: `GET /api/suscripciones`.

## Validación

```bash
curl -sf http://localhost:8080/api/suscripciones
```

Eventos: [`05_Contrato_Evento.md`](05_Contrato_Evento.md). Runbook: [`06_Operacion.md`](06_Operacion.md).

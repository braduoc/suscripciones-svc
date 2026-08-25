# Suscripciones (`suscripciones-svc`) — Spring Boot REST

Microservicio del caso **StreamVerse** (JVY0101). Planes, cobro recurrente y estado de suscripción (RF-06).

| | |
|---|---|
| **Tipo** | Spring Boot 3 REST API (Java 21) |
| **Base path** | `/api/suscripciones` |
| **Persistencia local** | H2 + JPA |
| **Persistencia prod (objetivo)** | Aurora Serverless (sin PAN) |
| **Eventos publicados** | `SuscripcionActivada`, `SuscripcionCancelada` |
| **Documentación** | [`docs/00_Resumen.md`](docs/00_Resumen.md) |

## Inicio rápido

```bash
mvn spring-boot:run
curl http://localhost:8080/api/suscripciones
```

Guías: [`docs/04_Despliegue.md`](docs/04_Despliegue.md) · [`docs/06_Operacion.md`](docs/06_Operacion.md)

## Estado actual vs producción

| Capacidad | Estado |
|---|---|
| CRUD REST | Implementado |
| Pasarela de pagos / PCI | Pendiente |
| Publicación EventBridge | Pendiente |
| Cache-aside para reproducción | Pendiente |

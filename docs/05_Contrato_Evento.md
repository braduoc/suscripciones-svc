# Suscripciones — Contrato de eventos (publicador)

Consumidor: `ms-notificaciones-svc`.

## SuscripcionActivada

| Envelope | Valor |
|---|---|
| `Source` | `streamverse.suscripciones` |
| `DetailType` | `SuscripcionActivada` |

Detail: `tipo=SUSCRIPCION_ACTIVADA`, `usuarioId`, `canal`, `asunto`, `mensaje`.

Archivo: [`events/put-events-suscripcion-activada.json`](../events/put-events-suscripcion-activada.json)

## SuscripcionCancelada

| Envelope | Valor |
|---|---|
| `Source` | `streamverse.suscripciones` |
| `DetailType` | `SuscripcionCancelada` |

Detail: `tipo=SUSCRIPCION_CANCELADA`, ...

Archivo: [`events/put-events-suscripcion-cancelada.json`](../events/put-events-suscripcion-cancelada.json)

## Cuándo publicar

- `POST` suscripción con `estado=activa` → Activada
- `PUT`/`DELETE` que cancele → Cancelada

## Prueba manual

```bash
aws events put-events --entries file://events/put-events-suscripcion-activada.json
```

## Estado en código

**Pendiente:** publisher en `SuscripcionService`.

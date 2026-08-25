# Suscripciones — Operación y troubleshooting

## Health check

```bash
curl -sf http://localhost:8080/api/suscripciones
```

## Problemas frecuentes

| Síntoma | Acción |
|---|---|
| Notificaciones no enviadas | Verificar put-events / publisher |
| ms-reproduccion no ve estado | Implementar cache-aside + endpoint by usuarioId |
| Datos PCI en logs | Nunca loguear tokens de pago |

## Seguridad (PCI)

- No almacenar PAN; tokenización en pasarela externa
- Aurora en red privada; cifrado en reposo

## Integraciones

| Servicio | Relación |
|---|---|
| ms-notificaciones | EventBridge |
| ms-reproduccion | Lectura estado (cache) |

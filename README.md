# SmartPark - Microservicio de Vehículos (ms-vehiculo)

Este componente forma parte de la arquitectura distribuida del ecosistema SmartPark. Gestiona el registro, persistencia y ciclo de vida de los vehículos autorizados.

## Integrantes
- Nicolas Rojas
- Elvira San Martin

## Especificación Técnica
- **Runtime**: Java 21
- **Framework**: Spring Boot 4.0.6
- **Arquitectura**: Patrón de diseño CSR (Controller-Service-Repository)

## Endpoints del Microservicio
- `GET /api/vehiculos` - Recupera la lista global de vehículos registrados.
- `POST /api/vehiculos` - Registra un nuevo vehículo (Sujeto a validación Bean JSR 380).

# vsiaf-backend (CRUD Oficinas)

## Variables de entorno
DB_HOST, DB_PORT, DB_NAME, DB_USER, DB_PASSWORD, CORS_ORIGINS (opcional)
Sin variables usa localhost:5432 / vsiaf_oficinas / postgres.

## Local
mvn spring-boot:run  ->  http://localhost:8080/swagger-ui/index.html

## Endpoints
- GET   /api/oficinas
- GET   /api/oficinas/{codOfic}
- POST  /api/oficinas              {"nombre":"...","observacion":"..."}
- PUT   /api/oficinas/{codOfic}    {"nombre":"...","observacion":"..."}
- PATCH /api/oficinas/{codOfic}/estado   {"activo":false}
"# vsiaf-backend-AlejoEricka" 

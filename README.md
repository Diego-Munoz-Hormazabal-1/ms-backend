# portafolio-backend (Spring Boot)

API REST del portafolio personal. Java 17, Spring Boot 3.3, JPA + MySQL, JWT, Swagger.

## Ejecutar
- Con MySQL (EC2/RDS):
  `DB_HOST=<IP_EC2> DB_USER=root DB_PASS=root mvn spring-boot:run`
- Sin MySQL (pruebas): `mvn spring-boot:run -Dspring-boot.run.profiles=h2`

Swagger: http://localhost:8080/swagger-ui.html

## Usuarios iniciales
| usuario | clave | rol |
|---|---|---|
| admin | 1234 | ADMIN |
| user | 1234 | USER |

## Permisos
| Endpoint | Público | USER | ADMIN |
|---|---|---|---|
| POST /api/auth/login, /register | sí | sí | sí |
| GET /api/noticias, /api/proyectos | sí | sí | sí |
| POST /api/mensajes | sí | sí | sí |
| POST/PUT/DELETE noticias y proyectos | no | no | sí |
| GET/DELETE /api/mensajes | no | no | sí |

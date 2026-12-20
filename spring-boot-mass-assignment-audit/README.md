# Spring Boot Mass Assignment Security Lab

A local educational case study of Mass Assignment and a DTO-based remediation.

**Scope:** This is a deliberately vulnerable local demo, not a finding against a live third-party website. Never deploy the vulnerable route.

## Requirements
- JDK 17+
- Maven 3.9+

## Run
```bash
mvn clean test
mvn spring-boot:run
```
App: `http://localhost:8080` (H2 in-memory; no external database setup).

## Reproduce the vulnerable pattern
```bash
curl -i -X POST http://localhost:8080/api/demo/vulnerable-register -H "Content-Type: application/json" -d '{"email":"vulnerable@example.com","passwordHash":"Password123!","role":"ADMIN"}'
```
Expected response: `role` is `ADMIN` in this intentionally unsafe demonstration.

## Verify the fix
```bash
curl -i -X POST http://localhost:8080/api/register -H "Content-Type: application/json" -d '{"email":"secure@example.com","password":"Password123!","role":"ADMIN"}'
```
Expected response: `role` remains `USER`, because the DTO does not expose the role and the service assigns it server-side.

## What is included
- Vulnerable and secure Spring Boot endpoints
- JPA entity, allow-listed request DTO, response DTO and service layer
- BCrypt password hashing
- MockMvc regression tests
- Faculty report and practical evidence checklist

Run `mvn clean test` and capture your own request/response screenshots before sharing. The lab does not implement a complete authentication or authorization system; the secure DTO pattern only fixes the demonstrated mass-assignment path.

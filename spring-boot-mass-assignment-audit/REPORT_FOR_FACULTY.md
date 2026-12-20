# Security Case Study: Mass Assignment and Privilege Escalation

**Environment:** Local Spring Boot application with an in-memory H2 database.  
**Status:** Reproduced in a deliberately vulnerable local demonstration. This is not a claim of a vulnerability found on a live third-party website.

## 1. Summary
Mass Assignment can occur when client-controlled JSON is bound directly to an internal entity. If the entity contains server-controlled fields such as `role`, `isAdmin`, `accountStatus`, or `ownerId`, a caller may influence values intended to be assigned only by trusted server-side logic.

## 2. Root cause demonstrated
The vulnerable route accepts `@RequestBody AppUser`. The entity contains a `role` property, so JSON containing `"role":"ADMIN"` can populate it before persistence.

## 3. Potential impact
If authorization logic later trusts the stored role, unauthorized role modification could lead to privilege escalation. A changed database field alone does not prove access to protected admin functionality; the application's authorization checks must also be assessed.

## 4. Remediation implemented
The secure route accepts a dedicated `RegisterRequest` DTO containing only email and password. The service maps these fields explicitly, hashes the password, and assigns `USER` on the server. A response DTO avoids returning the persistence entity directly.

Production recommendations:
1. Use allow-listed request DTOs for every create/update endpoint.
2. Map client-editable fields explicitly; avoid binding JSON directly to JPA entities.
3. Assign privileged fields only in trusted server-side workflows.
4. Enforce authorization independently on every privileged operation.
5. Add validation, audit logging, and regression tests.
6. Review all endpoints that update the same entity.
7. Consider rejecting unexpected fields with HTTP 400 where strict request schemas are appropriate.

## 5. Verification
Run `mvn clean test`. MockMvc tests check that the vulnerable demo can persist the supplied ADMIN role, the secure endpoint retains USER, and invalid email is rejected. Also run both curl commands in README and capture actual responses.

## 6. Limitations
This is a focused demonstration, not a complete identity system. It does not implement login, JWT/session authentication, role-protected admin endpoints, account verification, rate limiting, or a full threat model. The vulnerable route is for local reproduction only and must never be deployed. The DTO pattern fixes the demonstrated input path, not every possible application security issue.

## 7. Faculty discussion
- Should unexpected privileged fields be rejected with HTTP 400 or ignored while ensuring they cannot alter server state?
- How can a team enforce DTO-only input boundaries across a large Spring Boot codebase?
- What tests would detect a new mass-assignment path in another update endpoint?
- How should role changes be separated from ordinary profile updates and audited?

## 8. Evidence
Attach only evidence personally captured from the local application: vulnerable request/response, secure request/response, and successful test output. Record date, Java version, Maven version, and test client. Do not label local screenshots as evidence from a third-party website.

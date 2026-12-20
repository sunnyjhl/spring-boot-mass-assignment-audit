# Practical evidence checklist

Capture your own evidence after running the project:

1. `evidence/01-vulnerable-request.png` — POST to `/api/demo/vulnerable-register`.
2. `evidence/02-vulnerable-response.png` — response showing `role: ADMIN`.
3. `evidence/03-secure-request.png` — same extra role field sent to `/api/register`.
4. `evidence/04-secure-response.png` — response showing `role: USER`.
5. `evidence/05-tests-passed.png` — terminal showing `mvn clean test` succeeded.

Keep method, URL, request body, HTTP status and response visible. Use only localhost. Do not fabricate screenshots or claim unrun tests passed.

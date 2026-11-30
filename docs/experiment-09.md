# Experiment 9: Basic Authentication with Spring Security

## Aim
Protect the API so only authenticated users can reach student and course data.

```
Before: Browser -> Student API -> Student Records
After:  Browser -> Authentication -> Student API -> Student Records
```

## Implementation steps
1. **Dependency**: `spring-boot-starter-security`. On restart every endpoint is locked and the console prints
   `Using generated security password: ...` for the default user `user`.
2. **Fixed credentials** in `application.properties`:
   ```properties
   spring.security.user.name=admin
   spring.security.user.password=admin123
   ```
   (Local demo only. Use `http://localhost:8081/logout` or an Incognito window to log in again.)
3. **`config/SecurityConfig.java`** defines a `SecurityFilterChain` bean:
   - `csrf` disabled (stateless HTTP Basic API tested with cURL)
   - `GET /hello` → `permitAll()`
   - every other request → `authenticated()`
   - `httpBasic(withDefaults())`
4. **Tests** updated: protected calls in `StudentManagementApplicationTests` use `.with(httpBasic("admin", "admin123"))`, and four new tests check 401/200 behaviour (`spring-boot-starter-security-test`).

## Testing
Script: [`scripts/exp9-security-tests.bat`](../scripts/exp9-security-tests.bat)

| Test | Command | Expected |
|---|---|---|
| Public endpoint | `curl -i http://localhost:8081/hello` | 200, `Hello, Spring Boot!` |
| No credentials | `curl -i http://localhost:8081/students` | 401 Unauthorized |
| Correct credentials | `curl -i -u admin:admin123 http://localhost:8081/students` | 200 + records |
| Wrong password | `curl -i -u admin:wrong123 http://localhost:8081/students` | 401 Unauthorized |

Once `SecurityConfig` is in place, `curl` with `-u` must be used for every POST/PUT/DELETE as well, e.g.
```bat
curl -u admin:admin123 -X POST http://localhost:8081/students -H "Content-Type: application/json" -d "{\"name\":\"Neha\",\"email\":\"neha@example.com\"}"
```

## Key concepts
- **Authentication** verifies who the caller is before giving access.
- **Authorization rules** (`permitAll`, `authenticated`) decide which endpoints need it.
- **HTTP Basic** sends `username:password` Base64-encoded in the `Authorization` header on every request; only safe over HTTPS.
- Security is added as a filter chain in front of the controllers, so no controller, entity or repository code changed.
- CSRF protection matters for cookie/session browser apps; disabling it is only acceptable for this stateless API exercise.

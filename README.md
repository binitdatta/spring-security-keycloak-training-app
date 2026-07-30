# Spring Security + Keycloak Training Application

A complete Spring Boot **3.5.9** training project that demonstrates:

- Spring Security 6 with two ordered `SecurityFilterChain` beans
- OAuth 2.0 Authorization Code Grant with **OIDC and PKCE (S256)**
- Keycloak 26 as the identity provider and authorization server
- OIDC login, session creation, username display, and RP-initiated logout
- Realm-role mapping from Keycloak into Spring Security authorities
- Stateless JWT bearer-token protection for `/api/**`
- OAuth 2.0 Client Credentials Grant using a Keycloak service account
- HSQLDB, Spring Data JPA, customer CRUD, validation, and REST problem details
- Thymeleaf and a bright-blue Bootstrap 5 UI
- Training pages built with cards, tables, accordions, code panels, and protocol flows

> This is an educational POC. The included passwords and client secret are intentionally readable for a local demonstration. Replace them before adapting the design for any shared or production environment.

## Architecture

```text
Browser
  |
  | Authorization Code + PKCE / OIDC
  v
Keycloak 26 (localhost:8081)
  |
  | ID token + access token
  v
Spring Boot Web SecurityFilterChain (session + CSRF)
  |
  +--> Thymeleaf / Bootstrap UI
  +--> Customer service / HSQLDB

Service Client
  |
  | Client Credentials Grant
  v
Keycloak service account token
  |
  | Authorization: Bearer <JWT>
  v
Spring Boot API SecurityFilterChain (stateless)
  |
  +--> /api/customers
```

## Prerequisites

- Java 21
- Maven 3.9+
- Docker Desktop or another Docker Compose implementation

## 1. Start Keycloak 26

From the project directory:

```bash
docker compose up -d
```

The compose file runs `quay.io/keycloak/keycloak:26.7.0` and imports:

```text
keycloak/spring-security-training-realm.json
```

Keycloak URLs:

- Admin Console: `http://localhost:8081/admin`
- Realm: `http://localhost:8081/realms/spring-security-training`
- OIDC metadata: `http://localhost:8081/realms/spring-security-training/.well-known/openid-configuration`

Bootstrap Keycloak administrator:

```text
Username: admin
Password: admin
```

If the realm already exists, Keycloak will not overwrite it during startup import. To perform a clean re-import:

```bash
docker compose down
docker compose up -d
```

## 2. Start the Spring Boot application

```bash
mvn clean spring-boot:run
```

Open:

```text
http://localhost:8080
```

## Demo users

| User | Password | Realm roles | Expected behavior |
|---|---|---|---|
| `alice` | `Alice@12345` | `user` | Read customer data; cannot create, edit, or delete |
| `adminuser` | `Admin@12345` | `user`, `admin` | Full customer CRUD |

Service client:

| Client ID | Secret | Realm role |
|---|---|---|
| `spring-security-training-service` | `training-service-secret-change-me` | `api_client` |

## Recommended live demonstration

### A. Anonymous browser

1. Open `http://localhost:8080`.
2. Show that the home page and public training pages are available.
3. Attempt to open `/customers`.
4. Explain that Spring Security starts the OIDC authorization request.

### B. Standard user

1. Log in as `alice`.
2. Point out the username in the upper-right navbar.
3. Open **Customers**.
4. Show that the customer table is visible.
5. Explain why create, edit, and delete controls are absent.

### C. Administrator

1. Log out through the application navbar.
2. Explain that logout clears the Spring session and redirects through Keycloak's OIDC logout endpoint.
3. Log in as `adminuser`.
4. Create, edit, and delete a customer.
5. Explain how the Keycloak `admin` realm role becomes `ROLE_ADMIN`.

### D. Client Credentials

1. Open **Training → Client Credentials Demo** while logged in.
2. Click **Run Client Credentials Demo**.
3. The application obtains a service-account access token from Keycloak.
4. The application calls its own protected `GET /api/customers` endpoint using that token.
5. The page displays token metadata and returned customer records without exposing the full token.

## REST API

| Method | Endpoint | Required role |
|---|---|---|
| GET | `/api/customers` | `user`, `admin`, or `api_client` |
| GET | `/api/customers/{id}` | `user`, `admin`, or `api_client` |
| POST | `/api/customers` | `admin` |
| PUT | `/api/customers/{id}` | `admin` |
| DELETE | `/api/customers/{id}` | `admin` |

The API is stateless and does not use the browser's `JSESSIONID`. Every API request must carry a bearer access token.

## Test the client-credentials flow with curl

Obtain a token:

```bash
ACCESS_TOKEN=$(curl -s \
  -u spring-security-training-service:training-service-secret-change-me \
  -d grant_type=client_credentials \
  http://localhost:8081/realms/spring-security-training/protocol/openid-connect/token \
  | python3 -c "import json,sys; print(json.load(sys.stdin)['access_token'])")
```

Call the protected API:

```bash
curl -i \
  -H "Authorization: Bearer ${ACCESS_TOKEN}" \
  http://localhost:8080/api/customers
```

The service token has `ROLE_API_CLIENT`, so `GET` succeeds. A `POST`, `PUT`, or `DELETE` returns HTTP 403.

## Test Authorization Code + PKCE from Postman

The imported public client includes Postman's standard callback URL.

1. Create a request to `http://localhost:8080/api/customers`.
2. Open **Authorization** and choose **OAuth 2.0**.
3. Configure a new token:
   - Grant Type: `Authorization Code (With PKCE)`
   - Callback URL: `https://oauth.pstmn.io/v1/callback`
   - Auth URL: `http://localhost:8081/realms/spring-security-training/protocol/openid-connect/auth`
   - Access Token URL: `http://localhost:8081/realms/spring-security-training/protocol/openid-connect/token`
   - Client ID: `spring-security-training-web`
   - Client Secret: leave blank
   - Code Challenge Method: `SHA-256`
   - Scope: `openid profile email roles`
   - Client Authentication: send credentials without a client secret / public client
4. Select **Get New Access Token**.
5. Log in as `alice` or `adminuser`.
6. Use the token and call the API.

Use `alice` to demonstrate HTTP 403 on write operations. Use `adminuser` to demonstrate successful write operations.

Example POST body:

```json
{
  "customerNumber": "CUST-2001",
  "firstName": "Jordan",
  "lastName": "Lee",
  "email": "jordan.lee@example.com",
  "company": "Blue Horizon Logistics",
  "status": "ACTIVE"
}
```

## SecurityFilterChain design

### API chain — `@Order(1)`

- Matches `/api/**`
- Disables CSRF because authentication is bearer-token based and stateless
- Uses `SessionCreationPolicy.STATELESS`
- Configures the application as an OAuth 2.0 Resource Server
- Validates JWT signature and issuer using Keycloak's JWK set
- Converts `realm_access.roles` and client roles into `ROLE_*` authorities

### Web chain — `@Order(2)`

- Handles Thymeleaf pages
- Keeps CSRF protection enabled
- Uses OAuth 2.0 Login and OIDC
- Uses a public client with `client-authentication-method: none`
- Spring Security automatically applies PKCE for the public client
- Stores the authenticated `OidcUser` in the HTTP session
- Maps Keycloak realm roles from the ID token into Spring authorities
- Uses OIDC client-initiated logout

## Important files

```text
src/main/java/com/example/securitytraining/security/SecurityConfig.java
src/main/java/com/example/securitytraining/security/OAuth2ClientConfiguration.java
src/main/java/com/example/securitytraining/training/ClientCredentialsDemoService.java
src/main/java/com/example/securitytraining/api/CustomerRestController.java
src/main/resources/application.yml
src/main/resources/templates/training/
src/main/java/com/example/securitytraining/web/SecurityContextTrainingController.java
keycloak/spring-security-training-realm.json
docker-compose.yml
```

## Environment overrides

```bash
export KEYCLOAK_ISSUER_URI=http://localhost:8081/realms/spring-security-training
export KEYCLOAK_JWK_SET_URI=http://localhost:8081/realms/spring-security-training/protocol/openid-connect/certs
export KEYCLOAK_WEB_CLIENT_ID=spring-security-training-web
export KEYCLOAK_SERVICE_CLIENT_ID=spring-security-training-service
export KEYCLOAK_SERVICE_CLIENT_SECRET=training-service-secret-change-me
export APP_API_BASE_URL=http://localhost:8080
```

## Production-hardening considerations

- Use HTTPS for the application, Keycloak, token endpoint, and callbacks.
- Use confidential server-side clients where the architecture can securely protect a secret; use public clients and PKCE where secrets cannot be protected.
- Store secrets in a managed secret store rather than YAML or source control.
- Validate token audience in addition to issuer and signature.
- Use persistent databases for both the application and Keycloak.
- Configure secure cookies, reverse-proxy headers, trusted origins, and exact redirect URIs.
- Add structured audit logging for authentication, authorization failures, and administrative customer changes.
- Add integration tests with Testcontainers or a dedicated Keycloak test environment.
- Review access-token lifetimes, refresh-token policies, session limits, brute-force protection, MFA, and key rotation.

## Convenience script

After Keycloak and the Spring Boot application are running, execute:

```bash
./scripts/test-service-client.sh
```

The script obtains a client-credentials token and prints the protected customer API response.

``` 
git init
git add README.md
git commit -m "first commit"
git branch -M main
git remote add origin https://github.com/binitdatta/spring-security-keycloak-training-app.git
git push -u origin main
```
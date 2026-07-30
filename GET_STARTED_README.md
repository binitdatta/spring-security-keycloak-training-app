# Spring Security + Keycloak Training Application

A complete Spring Boot **3.5.9** training project demonstrating modern authentication and authorization with **Spring Security 6**, **OAuth 2.0**, **OpenID Connect**, **PKCE**, **JWT access tokens**, and **Keycloak 26**.

> **Training use only:** This repository contains readable demonstration passwords and a sample client secret so that the application is easy to run locally. Never reuse these credentials in a shared, test, staging, or production environment.

---

## What This Application Demonstrates

- Spring Security 6 with two ordered `SecurityFilterChain` beans
- OAuth 2.0 Authorization Code Grant
- OpenID Connect login
- Proof Key for Code Exchange using PKCE `S256`
- Keycloak 26 as the Identity Provider and Authorization Server
- Browser login, application session creation, and OIDC logout
- Keycloak realm-role mapping to Spring Security `ROLE_*` authorities
- Stateless JWT bearer-token security for `/api/**`
- OAuth 2.0 Client Credentials Grant for machine-to-machine access
- Spring Boot 3.5.9 and Java 21
- Spring MVC, Thymeleaf, and Bootstrap 5
- Spring Data JPA with an in-memory HSQLDB database
- Customer CRUD operations
- Public security-training pages and protected application functions

---

## Architecture

```text
Browser
   |
   | OAuth 2.0 Authorization Code Grant
   | OpenID Connect + PKCE (S256)
   v
Keycloak 26
http://localhost:8080
   |
   | Authorization code, ID token, and access token
   v
Spring Boot Web SecurityFilterChain
http://localhost:8089
   |
   +--> Thymeleaf and Bootstrap UI
   +--> Customer service
   +--> HSQLDB
   +--> HTTP session and CSRF protection

Service Client
   |
   | OAuth 2.0 Client Credentials Grant
   v
Keycloak service-account access token
   |
   | Authorization: Bearer <JWT>
   v
Spring Boot API SecurityFilterChain
   |
   +--> Stateless /api/** endpoints
```

---

# Local Installation Overview

This guide runs everything directly on the local machine.

**Docker is not required.**

Install the components in this order:

1. JDK 21
2. Apache Maven
3. Keycloak 26 standalone
4. IntelliJ IDEA free edition
5. Import the supplied Keycloak realm
6. Build the project with Maven
7. Run the packaged application with `java -jar`

---

# 1. Install JDK 21

This project requires a full **Java Development Kit**, not only a Java Runtime Environment.

Eclipse Temurin 21 is a convenient OpenJDK distribution for Windows and macOS.

Official download:

- https://adoptium.net/temurin/releases/?version=21

## 1.1 Install JDK 21 on Windows

### Option A: Install with Winget

Open **PowerShell as Administrator** and run:

```powershell
winget install EclipseAdoptium.Temurin.21.JDK
```

Close and reopen PowerShell after installation.

### Option B: Install with the MSI installer

1. Open the Eclipse Temurin JDK 21 download page.
2. Select:
    - Version: `21 - LTS`
    - Operating System: `Windows`
    - Architecture: `x64`
    - Package Type: `JDK`
3. Download the `.msi` installer.
4. Run the installer.
5. On the Custom Setup screen, enable:
    - **Add to PATH**
    - **Set or update JAVA_HOME**
6. Complete the installation.
7. Open a new PowerShell or Command Prompt window.

Verify the installation:

```powershell
java -version
javac -version
echo $env:JAVA_HOME
```

When using Command Prompt instead of PowerShell:

```cmd
java -version
javac -version
echo %JAVA_HOME%
```

The Java and Java compiler versions should begin with `21`.

## 1.2 Install JDK 21 on macOS

### Option A: Install with Homebrew

```bash
brew install --cask temurin@21
```

Verify the installation:

```bash
java -version
javac -version
/usr/libexec/java_home -V
```

Set Java 21 for the current terminal:

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 21)
export PATH="$JAVA_HOME/bin:$PATH"
```

To make this configuration persistent for the default macOS Zsh shell:

```bash
echo 'export JAVA_HOME=$(/usr/libexec/java_home -v 21)' >> ~/.zshrc
echo 'export PATH="$JAVA_HOME/bin:$PATH"' >> ~/.zshrc
source ~/.zshrc
```

### Option B: Install with the macOS PKG installer

1. Open the Eclipse Temurin JDK 21 download page.
2. Select:
    - Version: `21 - LTS`
    - Operating System: `macOS`
    - Architecture: `aarch64` for Apple Silicon or `x64` for an Intel Mac
    - Package Type: `JDK`
3. Download the `.pkg` installer.
4. Open the installer and complete the installation.
5. Open a new Terminal window.
6. Verify the installation:

```bash
java -version
javac -version
/usr/libexec/java_home -V
```

---

# 2. Install Apache Maven

The project uses Maven to download dependencies, compile Java source code, run tests, and create the executable Spring Boot JAR.

Official Maven download and installation pages:

- https://maven.apache.org/download.cgi
- https://maven.apache.org/install.html

Use Maven **3.9 or later**.

## 2.1 Install Maven on Windows

1. Download the Maven **Binary zip archive**. Do not download the source archive.
2. Extract the archive to a permanent directory, for example:

```text
C:\Tools\apache-maven-3.9.16
```

3. Open:

```text
Settings
  → System
  → About
  → Advanced system settings
  → Environment Variables
```

4. Under **System variables**, create:

```text
Variable name: MAVEN_HOME
Variable value: C:\Tools\apache-maven-3.9.16
```

5. Edit the system `Path` variable and add:

```text
%MAVEN_HOME%\bin
```

6. Confirm that `JAVA_HOME` points to JDK 21.
7. Close all PowerShell and Command Prompt windows.
8. Open a new terminal and verify Maven:

```powershell
mvn -version
```

The output should show Maven 3.9 or later and Java 21.

## 2.2 Install Maven on macOS

### Option A: Install with Homebrew

```bash
brew install maven
```

Verify the installation:

```bash
mvn -version
```

### Option B: Install manually

1. Download the Maven binary `.tar.gz` archive.
2. Extract it:

```bash
tar -xzf apache-maven-3.9.16-bin.tar.gz
```

3. Move it to a permanent location:

```bash
sudo mkdir -p /opt/maven
sudo mv apache-maven-3.9.16 /opt/maven/
```

4. Add Maven to `~/.zshrc`:

```bash
echo 'export MAVEN_HOME=/opt/maven/apache-maven-3.9.16' >> ~/.zshrc
echo 'export PATH="$MAVEN_HOME/bin:$PATH"' >> ~/.zshrc
source ~/.zshrc
```

5. Verify Maven:

```bash
mvn -version
```

The output should show Java 21.

---

# 3. Install and Run Keycloak 26 Standalone

This project uses a standalone Keycloak server running directly on the local machine.

Official Keycloak ZIP distribution guide:

- https://www.keycloak.org/getting-started/getting-started-zip

The application configuration expects:

```text
Keycloak:    http://localhost:8080
Application: http://localhost:8089
```

## 3.1 Download Keycloak

1. Download the Keycloak **26 ZIP distribution**.
2. Extract the ZIP file.

Example locations:

### Windows

```text
C:\Development\keycloak-26.7.0
```

### macOS

```text
~/Development/keycloak-26.7.0
```

The extracted directory should contain:

```text
bin/
conf/
data/
lib/
providers/
themes/
```

## 3.2 Start Keycloak on Windows

Open PowerShell or Command Prompt and change to the Keycloak directory:

```powershell
cd C:\Development\keycloak-26.7.0
```

Start Keycloak in local development mode and bootstrap a local administrator:

```powershell
bin\kc.bat start-dev --bootstrap-admin-username admin --bootstrap-admin-password admin
```

Keep this terminal window open.

Keycloak should become available at:

```text
http://localhost:8080
```

Admin Console:

```text
http://localhost:8080/admin
```

## 3.3 Start Keycloak on macOS

Open Terminal and change to the Keycloak directory:

```bash
cd ~/Development/keycloak-26.7.0
```

Start Keycloak in local development mode and bootstrap a local administrator:

```bash
bin/kc.sh start-dev --bootstrap-admin-username admin --bootstrap-admin-password admin
```

Keep this Terminal window open.

Keycloak should become available at:

```text
http://localhost:8080
```

Admin Console:

```text
http://localhost:8080/admin
```

## 3.4 Keycloak administrator credentials

For this local training environment:

```text
Username: admin
Password: admin
```

These credentials are deliberately simple and must never be used outside a local training environment.

## 3.5 Stop Keycloak

Return to the terminal running Keycloak and press:

```text
Control + C
```

---

# 4. Install IntelliJ IDEA

JetBrains now distributes IntelliJ IDEA as a unified product. Its essential Java functionality remains free and replaces what was previously called **IntelliJ IDEA Community Edition**.

Official download:

- https://www.jetbrains.com/idea/download/

## 4.1 Install IntelliJ IDEA on Windows

1. Download the Windows `.exe` installer.
2. Run the installer.
3. Recommended installation options:
    - Create a desktop shortcut
    - Add the IntelliJ `bin` directory to `PATH`
    - Add **Open Folder as Project**
    - Associate `.java`, `.xml`, and `.yml` files when appropriate
4. Complete the installation.
5. Start IntelliJ IDEA.
6. Continue with the free feature set when prompted about licensing.

## 4.2 Install IntelliJ IDEA on macOS

1. Download the correct disk image:
    - Apple Silicon for M-series Macs
    - Intel for older Intel-based Macs
2. Open the `.dmg` file.
3. Drag **IntelliJ IDEA** to the **Applications** folder.
4. Start IntelliJ IDEA from Applications, Launchpad, or Spotlight.
5. Continue with the free feature set when prompted about licensing.

---

# 5. Obtain and Open the Project

## 5.1 Clone the repository

```bash
git clone https://github.com/binitdatta/spring-security-keycloak-training-app.git
cd spring-security-keycloak-training-app
```

The project root should contain:

```text
pom.xml
README.md
keycloak/
src/
scripts/
```

## 5.2 Open the project in IntelliJ IDEA

1. Start IntelliJ IDEA.
2. Select **Open**.
3. Select the `spring-security-keycloak-training-app` directory.
4. Select **Trust Project** when prompted.
5. IntelliJ should detect the root `pom.xml` and import the project as a Maven project.
6. Wait for Maven dependency resolution to finish.

## 5.3 Configure JDK 21 in IntelliJ IDEA

Open:

```text
File
  → Project Structure
  → Project
```

Set:

```text
Project SDK: JDK 21
Language level: 21
```

Also verify the Maven runner JDK:

```text
Settings
  → Build, Execution, Deployment
  → Build Tools
  → Maven
  → Runner
```

Select JDK 21.

---

# 6. Import the Keycloak Realm JSON File

Keycloak must be running before completing this section.

## 6.1 Log in to the Keycloak Admin Console

Open:

```text
http://localhost:8080/admin
```

Log in with:

```text
Username: admin
Password: admin
```

## 6.2 Import the realm

1. Make sure the current realm is `master`.
2. Open **Manage realms**.
3. Select **Create realm**.
4. Select **Browse** or **Choose a file**.
5. Select:

```text
<project-directory>/keycloak/spring-security-training-realm.json
```

6. Confirm that the realm name is:

```text
spring-security-training
```

7. Select **Create**.

The import creates:

- Realm roles: `user`, `admin`, and `api_client`
- Browser client: `spring-security-training-web`
- Service client: `spring-security-training-service`
- Demo user: `alice`
- Demo administrator: `adminuser`
- Service account for the Client Credentials demonstration

## 6.3 Correct the browser-client application port

The Spring Boot application runs on port `8089`.

After importing the supplied realm, verify and update the browser client:

1. Select the `spring-security-training` realm.
2. Open **Clients**.
3. Select:

```text
spring-security-training-web
```

4. On the client settings page, set **Valid redirect URIs** to:

```text
http://localhost:8089/login/oauth2/code/keycloak
```

5. Set **Web origins** to:

```text
http://localhost:8089
```

6. In the logout settings, set **Valid post logout redirect URIs** to:

```text
http://localhost:8089/*
```

7. Save the changes.

This correction is required because the current realm JSON contains older application callback entries using port `8080`. Port `8080` is now used by the standalone Keycloak server.

## 6.4 Verify the realm

The realm issuer should be:

```text
http://localhost:8080/realms/spring-security-training
```

OIDC discovery metadata:

```text
http://localhost:8080/realms/spring-security-training/.well-known/openid-configuration
```

Opening the discovery URL should return a JSON document.

---

# 7. Build the Application with Maven

Open a new terminal in the project root.

Verify the prerequisites:

```bash
java -version
mvn -version
```

Both commands should report Java 21.

Build the application:

```bash
mvn clean package
```

Maven will:

1. Delete previous build output.
2. Download required dependencies.
3. Compile the source code.
4. Compile and execute tests.
5. Package the application as an executable Spring Boot JAR.

A successful build ends with:

```text
BUILD SUCCESS
```

The generated JAR should be:

```text
target/spring-security-keycloak-training-1.0.0.jar
```

To build without running tests:

```bash
mvn clean package -DskipTests
```

Use the test-skipping option only when necessary. The normal build should include tests.

---

# 8. Run the Application with `java -jar`

Keep Keycloak running in its original terminal window.

From the project root, run:

## Windows

```powershell
java -jar target\spring-security-keycloak-training-1.0.0.jar
```

## macOS

```bash
java -jar target/spring-security-keycloak-training-1.0.0.jar
```

The application should start on:

```text
http://localhost:8089
```

Open that URL in a browser.

Stop the application by returning to its terminal and pressing:

```text
Control + C
```

---

# 9. Demo Accounts

## Browser users

| User | Password | Realm roles | Expected access |
|---|---|---|---|
| `alice` | `Alice@12345` | `user` | Can view customer data but cannot create, edit, or delete |
| `adminuser` | `Admin@12345` | `user`, `admin` | Can perform full customer CRUD operations |

## Service client

| Client ID | Client secret | Realm role |
|---|---|---|
| `spring-security-training-service` | `training-service-secret-change-me` | `api_client` |

All credentials are for local training only.

---

# 10. Recommended Demonstration

## 10.1 Anonymous browser

1. Open `http://localhost:8089`.
2. Review the public training pages.
3. Attempt to open the protected Customers page.
4. Observe the redirect to Keycloak.
5. Explain that Spring Security initiated the OAuth 2.0 Authorization Code flow.

## 10.2 Standard user

1. Log in as `alice`.
2. Observe the username in the application navbar.
3. Open the Customers page.
4. Verify that customer records are visible.
5. Verify that create, edit, and delete controls are unavailable.

## 10.3 Administrator

1. Log out.
2. Log in as `adminuser`.
3. Open the Customers page.
4. Create, update, and delete a customer.
5. Explain how the Keycloak `admin` realm role becomes the Spring Security authority `ROLE_ADMIN`.

## 10.4 Client Credentials Grant

1. Log in to the web application.
2. Open **Training → Client Credentials Demo**.
3. Select **Run Client Credentials Demo**.
4. The application requests a service-account access token from Keycloak.
5. The application calls its own protected `GET /api/customers` endpoint.
6. The page displays token metadata and customer data without exposing the complete token.

---

# 11. REST API

| Method | Endpoint | Required role |
|---|---|---|
| `GET` | `/api/customers` | `user`, `admin`, or `api_client` |
| `GET` | `/api/customers/{id}` | `user`, `admin`, or `api_client` |
| `POST` | `/api/customers` | `admin` |
| `PUT` | `/api/customers/{id}` | `admin` |
| `DELETE` | `/api/customers/{id}` | `admin` |

The `/api/**` endpoints are stateless. Browser session cookies do not authenticate REST API calls. Every protected API request must carry a valid bearer access token.

---

# 12. Test the Client Credentials Flow

## 12.1 macOS command

Obtain an access token:

```bash
ACCESS_TOKEN=$(curl -s \
  -u spring-security-training-service:training-service-secret-change-me \
  -d grant_type=client_credentials \
  http://localhost:8080/realms/spring-security-training/protocol/openid-connect/token \
  | python3 -c "import json,sys; print(json.load(sys.stdin)['access_token'])")
```

Call the protected API:

```bash
curl -i \
  -H "Authorization: Bearer ${ACCESS_TOKEN}" \
  http://localhost:8089/api/customers
```

## 12.2 Included script

On macOS:

```bash
chmod +x scripts/test-service-client.sh
./scripts/test-service-client.sh
```

The service account has `ROLE_API_CLIENT`, so read operations succeed. Write operations require `ROLE_ADMIN` and should return HTTP `403 Forbidden`.

---

# 13. SecurityFilterChain Design

## API chain — `@Order(1)`

- Matches `/api/**`
- Uses `SessionCreationPolicy.STATELESS`
- Uses OAuth 2.0 Resource Server support
- Validates JWT signature and issuer against Keycloak
- Converts Keycloak roles to Spring Security authorities
- Disables CSRF for stateless bearer-token API calls
- Does not use the browser `JSESSIONID`

## Web chain — `@Order(2)`

- Handles the Thymeleaf application
- Uses OAuth 2.0 Login and OpenID Connect
- Uses a public OIDC client
- Uses PKCE `S256`
- Stores the authenticated `OidcUser` in the HTTP session
- Keeps CSRF protection enabled
- Maps Keycloak realm roles into Spring Security authorities
- Uses OIDC client-initiated logout

---

# 14. Important Project Files

```text
pom.xml

src/main/java/com/example/securitytraining/security/SecurityConfig.java
src/main/java/com/example/securitytraining/security/OAuth2ClientConfiguration.java

src/main/java/com/example/securitytraining/training/ClientCredentialsDemoService.java
src/main/java/com/example/securitytraining/api/CustomerRestController.java

src/main/resources/application.yml
src/main/resources/templates/
src/main/resources/static/

keycloak/spring-security-training-realm.json
scripts/test-service-client.sh
```

---

# 15. Default Local Configuration

The default application configuration uses:

```text
Spring Boot application: http://localhost:8089
Keycloak base URL:       http://localhost:8080
Realm:                   spring-security-training
Web client:              spring-security-training-web
Service client:          spring-security-training-service
```

Relevant environment overrides:

```text
SERVER_PORT
KEYCLOAK_ISSUER_URI
KEYCLOAK_JWK_SET_URI
KEYCLOAK_WEB_CLIENT_ID
KEYCLOAK_SERVICE_CLIENT_ID
KEYCLOAK_SERVICE_CLIENT_SECRET
APP_API_BASE_URL
SPRING_SECURITY_LOG_LEVEL
```

Example macOS override:

```bash
export SERVER_PORT=8089
export KEYCLOAK_ISSUER_URI=http://localhost:8080/realms/spring-security-training
export KEYCLOAK_JWK_SET_URI=http://localhost:8080/realms/spring-security-training/protocol/openid-connect/certs
export APP_API_BASE_URL=http://localhost:8089

java -jar target/spring-security-keycloak-training-1.0.0.jar
```

Example Windows PowerShell override:

```powershell
$env:SERVER_PORT="8089"
$env:KEYCLOAK_ISSUER_URI="http://localhost:8080/realms/spring-security-training"
$env:KEYCLOAK_JWK_SET_URI="http://localhost:8080/realms/spring-security-training/protocol/openid-connect/certs"
$env:APP_API_BASE_URL="http://localhost:8089"

java -jar target\spring-security-keycloak-training-1.0.0.jar
```

---

# 16. Troubleshooting

## `java` is not recognized

JDK 21 is not installed correctly or its `bin` directory is not on `PATH`.

Verify:

```bash
java -version
javac -version
```

On Windows, verify `JAVA_HOME` and reopen the terminal after changing environment variables.

## `mvn` is not recognized

Maven's `bin` directory is not on `PATH`.

Verify:

```bash
mvn -version
```

## Maven is using the wrong Java version

Run:

```bash
mvn -version
```

The Java version displayed by Maven must be 21.

On macOS:

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 21)
```

Then run `mvn -version` again.

## Port 8080 is already in use

Keycloak cannot start because another process is using its port.

### macOS

```bash
lsof -i :8080
```

### Windows

```cmd
netstat -ano | findstr :8080
```

Stop the conflicting process or configure Keycloak to use another port. Changing the Keycloak port also requires changing the application's issuer and JWK Set URLs.

## Port 8089 is already in use

The Spring Boot application cannot start because another process is using its port.

### macOS

```bash
lsof -i :8089
```

### Windows

```cmd
netstat -ano | findstr :8089
```

## `Unable to resolve Configuration with the provided Issuer`

Confirm that:

1. Keycloak is running.
2. The `spring-security-training` realm was imported.
3. This URL opens successfully:

```text
http://localhost:8080/realms/spring-security-training/.well-known/openid-configuration
```

## Keycloak displays `Invalid parameter: redirect_uri`

Open:

```text
Keycloak Admin Console
  → spring-security-training
  → Clients
  → spring-security-training-web
```

Confirm:

```text
Valid redirect URIs:
http://localhost:8089/login/oauth2/code/keycloak

Web origins:
http://localhost:8089

Valid post logout redirect URIs:
http://localhost:8089/*
```

## The realm already exists

Keycloak will not allow another realm with the same name.

For a clean local re-import:

1. Stop the Spring Boot application.
2. Open the Keycloak Admin Console.
3. Switch to the `spring-security-training` realm.
4. Open **Realm settings**.
5. Delete the realm.
6. Return to the `master` realm.
7. Import the JSON file again.
8. Reapply the port `8089` browser-client settings.

## Application starts but login fails

Verify that Keycloak is still running in a separate terminal and that the imported realm is enabled.

## Rebuild after source-code changes

```bash
mvn clean package
java -jar target/spring-security-keycloak-training-1.0.0.jar
```

---

# 17. Production-Hardening Considerations

This project is deliberately optimized for local education, not production deployment.

For production systems:

- Use HTTPS for Keycloak, the application, token endpoints, and callback URLs.
- Never store client secrets or passwords in source control.
- Use a managed secrets platform.
- Use a persistent, production-grade database for Keycloak.
- Use a persistent database for application data.
- Validate token issuer, signature, expiration, and audience.
- Configure exact redirect URIs and trusted web origins.
- Use secure, HTTP-only, and appropriately configured SameSite cookies.
- Configure reverse-proxy and forwarded-header handling carefully.
- Enable audit logging for authentication and authorization events.
- Configure MFA where appropriate.
- Review access-token and refresh-token lifetimes.
- Configure brute-force protection and session limits.
- Establish signing-key rotation procedures.
- Remove all demonstration users, passwords, and client secrets.

---

# 18. Official Documentation

- Keycloak ZIP installation:
  https://www.keycloak.org/getting-started/getting-started-zip
- Keycloak realm import and export:
  https://www.keycloak.org/server/importExport
- Eclipse Temurin JDK:
  https://adoptium.net/temurin/releases/?version=21
- Apache Maven installation:
  https://maven.apache.org/install.html
- IntelliJ IDEA installation:
  https://www.jetbrains.com/help/idea/installation-guide.html

---

## License and Usage

This repository is intended for software-security education, demonstrations, and proof-of-concept development. Review and adapt its configuration before using any part of it outside a local training environment.

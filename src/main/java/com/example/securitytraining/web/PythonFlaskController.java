package com.example.securitytraining.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Controller for the Python 3.x + Flask + Keycloak training series.
 *
 * These pages are educational pages rendered by the Spring Boot
 * Spring Security Lab application. They describe the separate
 * Python Flask VendorGate application.
 */
@Controller
@RequestMapping("/keycloak/flask-series")
public class PythonFlaskController {

    /**
     * Episode 01
     *
     * Explains:
     * - VendorGate architecture
     * - PyCharm project structure
     * - Flask package organization
     * - API / Auth / Main blueprints
     * - Templates and static resources
     * - Database scripts
     * - Keycloak realm configuration
     * - WSGI / Gunicorn startup structure
     */
    @GetMapping("/01-architecture")
    public String architecture() {

        return "keycloak/flask-series/01-architecture";
    }

    /**
     * Episode 02
     *
     * Explains:
     * - VendorGate architecture
     * - PyCharm project structure
     * - Flask package organization
     * - API / Auth / Main blueprints
     * - Templates and static resources
     * - Database scripts
     * - Keycloak realm configuration
     * - WSGI / Gunicorn startup structure
     */
    @GetMapping("/run-locally")
    public String runLocally() {
        return "keycloak/flask-series/run-locally";
    }

    @GetMapping("/03-python-dependencies")
    public String pythonDependencies() {
        return "keycloak/flask-series/03-python-dependencies";
    }

    @GetMapping("/04-environment-configuration")
    public String environmentConfiguration() {
        return "keycloak/flask-series/04-environment-configuration";
    }

    @GetMapping("/05-sqlalchemy-models")
    public String sqlalchemyModels() {
        return "keycloak/flask-series/05-sqlalchemy-models";
    }

    @GetMapping("/06-config-py")
    public String configPy() {
        return "keycloak/flask-series/06-config-py";
    }

    @GetMapping("/07-route-protection-decorators")
    public String routeProtectionDecorators() {
        return "keycloak/flask-series/07-route-protection-decorators";
    }

    @GetMapping("/08-jwt-secured-rest-api")
    public String jwtSecuredRestApi() {
        return "keycloak/flask-series/08-jwt-secured-rest-api";
    }

    @GetMapping("/09-oidc-authentication-flow")
    public String oidcAuthenticationFlow() {
        return "keycloak/flask-series/09-oidc-authentication-flow";
    }

    @GetMapping("/10-main-ui-routes")
    public String mainUiRoutes() {
        return "keycloak/flask-series/10-main-ui-routes";
    }

    @GetMapping("/11-keycloak-realm")
    public String keycloakRealm() {
        return "keycloak/flask-series/11-keycloak-realm";
    }

    @GetMapping("/12-application-factory")
    public String applicationFactory() {
        return "keycloak/flask-series/12-application-factory";
    }

    @GetMapping("/13-runtime-entrypoints")
    public String runtimeEntrypoints() {
        return "keycloak/flask-series/13-runtime-entrypoints";
    }

    @GetMapping("/14-jinja-bootstrap-ui")
    public String jinjaBootstrapUi() {
        return "keycloak/flask-series/14-jinja-bootstrap-ui";
    }

    @GetMapping("/15-ui-api-integration")
    public String uiApiIntegration() {
        return "keycloak/flask-series/15-ui-api-integration";
    }

    @GetMapping("/16-postman-api-testing")
    public String postmanApiTesting() {
        return "keycloak/flask-series/16-postman-api-testing";
    }

    @GetMapping("/17-session-token-refresh-lifecycle")
    public String sessionTokenRefreshLifecycle() {
        return "keycloak/flask-series/17-session-token-refresh-lifecycle";
    }

    @GetMapping("/18-production-hardening")
    public String productionHardening() {
        return "keycloak/flask-series/18-production-hardening";
    }


}
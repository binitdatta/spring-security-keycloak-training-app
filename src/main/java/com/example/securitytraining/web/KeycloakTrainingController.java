package com.example.securitytraining.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/keycloak")
public class KeycloakTrainingController {

    @GetMapping("/custom-themes")
    String customThemes() {
        return "keycloak/custom-themes";
    }

    @GetMapping("/kubernetes-theme-deployment")
    String kubernetesThemeDeployment() {
        return "keycloak/kubernetes-theme-deployment";
    }

    @GetMapping("/product-overview")
    String productOverview() {
        return "keycloak/product-overview";
    }

    @GetMapping("/multi-customer-theme-lab")
    String multiCustomerThemeLab() {
        return "keycloak/multi-customer-theme-lab";
    }

    @GetMapping("/rest-api-series/01-architecture")
    public String restApiSeriesEpisode01Architecture() {
        return "keycloak/rest-api-series/01-architecture";
    }

    @GetMapping("/rest-api-series/03-keycloak-realm-client")
    public String restApiSeriesEpisode03KeycloakRealmClient() {
        return "keycloak/rest-api-series/03-keycloak-realm-client";
    }

    @GetMapping("/rest-api-series/04-resource-server")
    public String restApiSeriesEpisode04ResourceServer() {
        return "keycloak/rest-api-series/04-resource-server";
    }

    @GetMapping("/rest-api-series/08-method-security")
    public String restApiSeriesEpisode09MethodSecurity() {
        return "keycloak/rest-api-series/09-method-security";
    }

    @GetMapping("/rest-api-series/05-security-filter-chain")
    public String securityFilterChain() {
        return "keycloak/rest-api-series/05-security-filter-chain";
    }

    @GetMapping("/rest-api-series/06-jwt-validation-jwks")
    public String jwtValidationAndJwks() {
        return "keycloak/rest-api-series/06-jwt-validation-jwks";
    }

    @GetMapping("/rest-api-series/07-roles-authorities")
    public String rolesAndAuthorities() {
        return "keycloak/rest-api-series/07-roles-authorities";
    }

    @GetMapping("/rest-api-series/09-postman-testing")
    public String restApiSeriesEpisode10PostmanTesting() {
        return "keycloak/rest-api-series/10-postman-testing";
    }

    @GetMapping("/rest-api-series/run-locally")
    public String keycloakEcommerceRunLocally() {
        return "keycloak/rest-api-series/run-locally";
    }

    @GetMapping("/rest-api-series/postman-collection-walkthrough")
    public String postmanCollectionWalkthrough() {
        return "keycloak/rest-api-series/postman-collection-walkthrough";
    }

    @GetMapping("/rest-api-series/postman-public-customer-api")
    public String postmanPublicCustomerApi() {
        return "keycloak/rest-api-series/10b-postman-public-customer-api";
    }

    @GetMapping("/rest-api-series/postman-customer-admin-operations")
    public String postmanCustomerAdminOperations() {
        return "keycloak/rest-api-series/10c-postman-customer-admin-operations";
    }


    @GetMapping("/rest-api-series/10-401-403")
    public String restApiSeriesEpisode11Http401Vs403() {
        return "keycloak/rest-api-series/10-http-401-403";
    }

    @GetMapping("/rest-api-series/11-client-credentials")
    public String restApiSeriesEpisode12ClientCredentials() {
        return "keycloak/rest-api-series/11-client-credentials";
    }

    @GetMapping("/rest-api-series/12-production-hardening")
    public String restApiSeriesEpisode13ProductionHardening() {
        return "keycloak/rest-api-series/12-production-hardening";
    }

}
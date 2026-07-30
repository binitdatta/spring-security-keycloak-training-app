package com.example.securitytraining.training;

import com.example.securitytraining.customer.CustomerResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.security.oauth2.client.OAuth2AuthorizeRequest;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class ClientCredentialsDemoService {

    private final OAuth2AuthorizedClientManager authorizedClientManager;
    private final RestClient restClient;
    private final String clientRegistrationId;
    private final String apiBaseUrl;

    public ClientCredentialsDemoService(
            OAuth2AuthorizedClientManager authorizedClientManager,
            RestClient restClient,
            @Value("${app.security.client-registration-id}") String clientRegistrationId,
            @Value("${app.api-base-url}") String apiBaseUrl) {
        this.authorizedClientManager = authorizedClientManager;
        this.restClient = restClient;
        this.clientRegistrationId = clientRegistrationId;
        this.apiBaseUrl = apiBaseUrl;
    }

    public ClientCredentialsDemoResult execute() {
        OAuth2AuthorizeRequest authorizeRequest = OAuth2AuthorizeRequest
                .withClientRegistrationId(clientRegistrationId)
                .principal("spring-security-training-service")
                .build();

        OAuth2AuthorizedClient authorizedClient = authorizedClientManager.authorize(authorizeRequest);
        if (authorizedClient == null) {
            throw new IllegalStateException("Keycloak did not issue a client-credentials access token.");
        }

        OAuth2AccessToken token = authorizedClient.getAccessToken();
        List<CustomerResponse> customers = restClient.get()
                .uri(apiBaseUrl + "/api/customers")
                .headers(headers -> headers.setBearerAuth(token.getTokenValue()))
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});

        return new ClientCredentialsDemoResult(
                "service-account-spring-security-training-service",
                token.getTokenType().getValue(),
                token.getIssuedAt(),
                token.getExpiresAt(),
                token.getScopes().stream().sorted().toList(),
                customers == null ? List.of() : customers
        );
    }
}

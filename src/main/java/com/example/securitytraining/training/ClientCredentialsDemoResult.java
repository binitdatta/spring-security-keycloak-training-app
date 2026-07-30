package com.example.securitytraining.training;

import com.example.securitytraining.customer.CustomerResponse;

import java.time.Instant;
import java.util.List;

public record ClientCredentialsDemoResult(
        String principal,
        String tokenType,
        Instant issuedAt,
        Instant expiresAt,
        List<String> scopes,
        List<CustomerResponse> customers
) {
}

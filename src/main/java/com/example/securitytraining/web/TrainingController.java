package com.example.securitytraining.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/training")
public class TrainingController {

    @GetMapping
    String trainingHome() {
        return "training/index";
    }

    @GetMapping("/authentication")
    String authentication() {
        return "training/authentication";
    }

    @GetMapping("/filter-chain")
    String filterChain() {
        return "training/filter-chain";
    }

    @GetMapping("/application-yml")
    String applicationYml() {
        return "training/application-yml";
    }

    @GetMapping("/oauth2-oidc")
    String oauth2Oidc() {
        return "training/oauth2-oidc";
    }

    @GetMapping("/http-login-logout")
    String httpLoginLogout() {
        return "training/http-login-logout-with-keycloak-cookies";
    }

    @GetMapping("/cryptography-pki-tls")
    String cryptographyPkiTls() {
        return "training/cryptography-pki-tls";
    }

    @GetMapping("/tokens-claims")
    String tokensClaims() {
        return "training/tokens-claims";
    }

    @GetMapping("/career-capital")
    String careerCapital() {
        return "training/career-capital";
    }

    @GetMapping("/security-configuration-code")
    String securityConfigurationCode() {
        return "training/security-configuration-code";
    }

    @GetMapping("/global-dns")
    String globalDns() {
        return "training/global-dns";
    }


}

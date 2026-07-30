package com.example.securitytraining.web;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/training/security-context")
public class SecurityContextTrainingController {

    @GetMapping
    String securityContext(Authentication authentication, Model model) {
        model.addAttribute("authenticationClass", authentication.getClass().getSimpleName());
        model.addAttribute("principalClass", authentication.getPrincipal().getClass().getSimpleName());
        model.addAttribute("principalName", authentication.getName());
        model.addAttribute("authorities", authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .sorted()
                .toList());
        model.addAttribute("oidcClaims", safeOidcClaims(authentication));
        return "training/security-context";
    }

    private Map<String, Object> safeOidcClaims(Authentication authentication) {
        if (!(authentication.getPrincipal() instanceof OidcUser oidcUser)) {
            return Map.of();
        }

        List<String> claimNames = List.of(
                "sub", "preferred_username", "email", "email_verified",
                "given_name", "family_name", "iss", "aud", "iat", "exp",
                "auth_time", "sid", "realm_access", "resource_access"
        );
        Map<String, Object> selectedClaims = new LinkedHashMap<>();
        claimNames.forEach(name -> {
            Object value = oidcUser.getClaims().get(name);
            if (value != null) {
                selectedClaims.put(name, value);
            }
        });
        return selectedClaims;
    }
}

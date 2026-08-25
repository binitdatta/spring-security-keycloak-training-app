package com.example.securitytraining.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.core.convert.converter.Converter;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.oidc.web.logout.OidcClientInitiatedLogoutSuccessHandler;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.core.oidc.user.OidcUserAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    @Order(1)
    SecurityFilterChain apiSecurityFilterChain(HttpSecurity http) throws Exception {
        http
                .securityMatcher("/api/**")
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers(HttpMethod.GET, "/api/customers/**")
                        .hasAnyRole("USER", "ADMIN", "API_CLIENT")
                        .requestMatchers(HttpMethod.POST, "/api/customers/**")
                        .hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/customers/**")
                        .hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/customers/**")
                        .hasRole("ADMIN")
                        .anyRequest()
                        .authenticated())
                .oauth2ResourceServer(resourceServer -> resourceServer
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(
                                jwtAuthenticationConverter())));

        return http.build();
    }

    @Bean
    @Order(2)
    SecurityFilterChain webSecurityFilterChain(
            HttpSecurity http,
            ClientRegistrationRepository clientRegistrationRepository)
            throws Exception {

        http
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers(
                                "/",
                                "/css/**",
                                "/js/**",
                                "/images/**",
                                "/error")
                        .permitAll()

                        .requestMatchers(
                                "/training",
                                "/training/authentication",
                                "/training/filter-chain",
                                "/training/application-yml",
                                "/training/oauth2-oidc",
                                "/training/http-login-logout",
                                "/training/cryptography-pki-tls",
                                "/training/tokens-claims",
                                "/training/career-capital",
                                "/training/security-configuration-code",
                                "/training/global-dns",
                                "/enterprise-architecture",
                                "/enterprise-architecture/**",
                                "/product-management-business-analysis",
                                "/product-management-business-analysis/**")
                        .permitAll()

                        .requestMatchers(
                                "/customers/new",
                                "/customers/*/edit")
                        .hasRole("ADMIN")

                        .requestMatchers(HttpMethod.POST, "/customers/**")
                        .hasRole("ADMIN")

                        .requestMatchers(
                                "/customers/**",
                                "/training/client-credentials/**",
                                "/training/security-context/**")
                        .authenticated()

                        .anyRequest()
                        .authenticated())

                .oauth2Login(oauth2 -> oauth2
                        .userInfoEndpoint(userInfo -> userInfo
                                .userAuthoritiesMapper(
                                        this::mapOidcAuthorities)))

                .oauth2Client(Customizer.withDefaults())

                .logout(logout -> logout
                        .logoutSuccessHandler(
                                oidcLogoutSuccessHandler(
                                        clientRegistrationRepository))
                        .invalidateHttpSession(true)
                        .clearAuthentication(true)
                        .deleteCookies("JSESSIONID"));

        return http.build();
    }

    private LogoutSuccessHandler oidcLogoutSuccessHandler(
            ClientRegistrationRepository repository) {

        OidcClientInitiatedLogoutSuccessHandler handler =
                new OidcClientInitiatedLogoutSuccessHandler(repository);

        handler.setPostLogoutRedirectUri("{baseUrl}/");

        return handler;
    }

    private Collection<? extends GrantedAuthority> mapOidcAuthorities(
            Collection<? extends GrantedAuthority> authorities) {

        Set<GrantedAuthority> mapped = new HashSet<>(authorities);

        authorities.stream()
                .filter(OidcUserAuthority.class::isInstance)
                .map(OidcUserAuthority.class::cast)
                .forEach(authority -> {
                    addRealmRoles(
                            mapped,
                            authority.getIdToken().getClaims());

                    addClientRoles(
                            mapped,
                            authority.getIdToken().getClaims());
                });

        return mapped;
    }

    @Bean
    JwtAuthenticationConverter jwtAuthenticationConverter() {
        JwtGrantedAuthoritiesConverter scopes =
                new JwtGrantedAuthoritiesConverter();

        Converter<Jwt, Collection<GrantedAuthority>> converter = jwt -> {
            Collection<GrantedAuthority> granted =
                    new ArrayList<>(scopes.convert(jwt));

            addRealmRoles(granted, jwt.getClaims());
            addClientRoles(granted, jwt.getClaims());

            return granted;
        };

        JwtAuthenticationConverter authenticationConverter =
                new JwtAuthenticationConverter();

        authenticationConverter.setPrincipalClaimName(
                "preferred_username");

        authenticationConverter.setJwtGrantedAuthoritiesConverter(
                converter);

        return authenticationConverter;
    }

    private void addRealmRoles(
            Collection<GrantedAuthority> target,
            Map<String, Object> claims) {

        Object realmAccessObject = claims.get("realm_access");

        if (!(realmAccessObject instanceof Map<?, ?> realmAccess)) {
            return;
        }

        Object rolesObject = realmAccess.get("roles");

        if (!(rolesObject instanceof Collection<?> roles)) {
            return;
        }

        for (Object role : roles) {
            addRole(target, role);
        }
    }

    private void addClientRoles(
            Collection<GrantedAuthority> target,
            Map<String, Object> claims) {

        Object resourceAccessObject = claims.get("resource_access");

        if (!(resourceAccessObject instanceof Map<?, ?> resourceAccess)) {
            return;
        }

        for (Object clientAccessObject : resourceAccess.values()) {
            if (!(clientAccessObject instanceof Map<?, ?> clientAccess)) {
                continue;
            }

            Object rolesObject = clientAccess.get("roles");

            if (!(rolesObject instanceof Collection<?> roles)) {
                continue;
            }

            for (Object role : roles) {
                addRole(target, role);
            }
        }
    }

    private void addRole(
            Collection<GrantedAuthority> target,
            Object role) {

        String roleName = String.valueOf(role).trim();

        if (!roleName.isEmpty()) {
            target.add(new SimpleGrantedAuthority(
                    "ROLE_" + roleName.toUpperCase()));
        }
    }
}
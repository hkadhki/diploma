package org.example.gatewayservice.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.security.oauth2.core.oidc.OidcIdToken;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthInfoController {

    private static final Logger log = LoggerFactory.getLogger(AuthInfoController.class);

    @GetMapping("/access-token")
    public OAuth2AccessToken getAccessToken(@RegisteredOAuth2AuthorizedClient OAuth2AuthorizedClient client) {
        log.info("Retrieving access token for client: {}", client.getClientRegistration().getClientId());
        OAuth2AccessToken accessToken = client.getAccessToken();
        log.debug("Access token type: {}, scopes: {}", accessToken.getTokenType(), accessToken.getScopes());
        return accessToken;
    }

    @GetMapping("/id-token")
    public OidcIdToken getIdToken(@AuthenticationPrincipal OidcUser oidcUser) {
        if (oidcUser == null) {
            log.warn("OIDC user is null in getIdToken endpoint");
            return null;
        }
        log.info("Retrieving ID token for user: {}", oidcUser.getSubject());
        OidcIdToken idToken = oidcUser.getIdToken();
        log.debug("ID token issued at: {}, expires at: {}", idToken.getIssuedAt(), idToken.getExpiresAt());
        return idToken;
    }
}

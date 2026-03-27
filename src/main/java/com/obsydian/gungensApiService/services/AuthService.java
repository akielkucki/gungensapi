package com.obsydian.gungensApiService.services;

import com.obsydian.gungensApiService.models.Role;
import io.javalin.http.Context;
import io.javalin.http.Header;
import io.javalin.http.UnauthorizedResponse;
import io.javalin.security.RouteRole;

import java.util.Base64;
import java.util.Set;

public class AuthService {

    private final String apiKey;

    public AuthService(String apiKey) {
        this.apiKey = apiKey;
    }

    public void handleAccess(Context ctx) {
        Set<? extends RouteRole> permittedRoles = ctx.routeRoles();

        if (permittedRoles.contains(Role.ANYONE)) {
            return;
        }

        String authHeader = ctx.header(Header.AUTHORIZATION);
        if (authHeader == null || !authHeader.startsWith("Basic ")) {
            ctx.header(Header.WWW_AUTHENTICATE, "Basic realm=\"GungensAPI\"");
            throw new UnauthorizedResponse("Missing or invalid Authorization header");
        }

        String decoded;
        try {
            decoded = new String(Base64.getDecoder().decode(authHeader.substring(6)));
        } catch (IllegalArgumentException e) {
            throw new UnauthorizedResponse("Malformed Basic auth header");
        }

        // Expected format: <ignored-username>:<api-key>
        String[] parts = decoded.split(":", 2);
        if (parts.length != 2 || !parts[1].equals(apiKey)) {
            ctx.header(Header.WWW_AUTHENTICATE, "Basic realm=\"GungensAPI\"");
            throw new UnauthorizedResponse("Invalid API key");
        }
    }
}

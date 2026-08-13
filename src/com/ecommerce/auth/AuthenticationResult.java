package com.ecommerce.auth;

public class AuthenticationResult {

    private final boolean authenticated;
    private final String username;

    public AuthenticationResult(
        boolean authenticated,
        String username
    ) {
        this.authenticated = authenticated;
        this.username = username;
    }

    public boolean isAuthenticated() {
        return authenticated;
    }

    public String getUsername() {
        return username;
    }
}
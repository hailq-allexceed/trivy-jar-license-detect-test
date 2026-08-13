package com.ecommerce.auth;

public class EcommerceAuthMain {

    public static void main(String[] args) {

        System.out.println(
            "[AUTH] Ecommerce Auth started"
        );

        AuthService authService =
            new AuthService();

        AuthenticationResult result =
            authService.authenticate(
                "admin",
                "secret"
            );

        System.out.println(
            "[AUTH] User: "
            + result.getUsername()
        );

        System.out.println(
            "[AUTH] Authenticated: "
            + result.isAuthenticated()
        );

        System.out.println(
            "[AUTH] Ecommerce Auth finished"
        );
    }
}
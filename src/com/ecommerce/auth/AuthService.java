package com.ecommerce.auth;

import org.apache.commons.lang3.StringUtils;

public class AuthService {

    public AuthenticationResult authenticate(
        String username,
        String password
    ) {

        username = StringUtils.trimToEmpty(username);
        password = StringUtils.trimToEmpty(password);

        System.out.println(
            "[AUTH] Authenticating user: " + username
        );

        boolean valid =
            "admin".equals(username)
            && "secret".equals(password);

        if (valid) {

            System.out.println(
                "[AUTH] Authentication successful"
            );

            return new AuthenticationResult(
                true,
                username
            );
        }

        System.out.println(
            "[AUTH] Authentication failed"
        );

        return new AuthenticationResult(
            false,
            username
        );
    }
}
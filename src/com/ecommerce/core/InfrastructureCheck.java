package com.ecommerce.core;

public class InfrastructureCheck {

    public static void checkOracleDriver() {

        try {

            Class.forName(
                "oracle.jdbc.OracleDriver"
            );

            System.out.println(
                "[INFRA] Oracle JDBC driver detected"
            );

        } catch (ClassNotFoundException e) {

            System.err.println(
                "[INFRA] Oracle JDBC driver not found"
            );
        }
    }
}
package com.kamalesh.helpdesk.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            System.getenv("HELPDESK_DB_URL");

    private static final String USERNAME =
            System.getenv("HELPDESK_DB_USERNAME");

    private static final String PASSWORD =
            System.getenv("HELPDESK_DB_PASSWORD");

    public static Connection getConnection() throws SQLException {

        if (URL == null || USERNAME == null || PASSWORD == null
                || URL.isBlank() || USERNAME.isBlank() || PASSWORD.isBlank()) {
            throw new SQLException(
                    "Database environment variables are not configured!"
            );
        }

        try {
            Class.forName("oracle.jdbc.OracleDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Oracle JDBC Driver not found!", e);
        }

        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
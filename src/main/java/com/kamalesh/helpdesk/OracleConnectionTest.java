
package com.kamalesh.helpdesk;

import com.kamalesh.helpdesk.config.DBConnection;

import java.sql.Connection;
import java.sql.SQLException;

public class OracleConnectionTest {

    public static void main(String[] args) {

        try (Connection con = DBConnection.getConnection()) {

            System.out.println("Oracle Database Connected Successfully!");
            System.out.println("Connection is active: " + !con.isClosed());

        } catch (SQLException e) {

            System.out.println("Database Connection Failed!");
            e.printStackTrace();
        }
    }
}

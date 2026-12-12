
package com.kamalesh.helpdesk.util;

import com.kamalesh.helpdesk.config.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class ResetAdminPassword {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            System.out.print("Enter admin email: ");
            String email = scanner.nextLine().trim();

            System.out.print("Enter new password: ");
            String password = scanner.nextLine();

            if (email.isEmpty() || password.length() < 8) {
                System.out.println(
                        "Email is required and password must have at least 8 characters."
                );
                return;
            }

            String passwordHash =
                    PasswordUtil.hashPassword(password);

            String sql =
                    "UPDATE ADMINS SET PASSWORD_HASH = ? " +
                            "WHERE EMAIL = ? AND ACCOUNT_STATUS = 'ACTIVE'";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, passwordHash);
                ps.setString(2, email);

                int updated = ps.executeUpdate();

                if (updated == 1) {
                    System.out.println(
                            "Admin password updated successfully."
                    );
                } else {
                    System.out.println(
                            "No active admin account found for that email."
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

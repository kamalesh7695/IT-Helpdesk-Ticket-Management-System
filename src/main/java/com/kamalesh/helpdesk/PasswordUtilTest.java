package com.kamalesh.helpdesk;

import com.kamalesh.helpdesk.util.PasswordUtil;

public class PasswordUtilTest {

    public static void main(String[] args) throws Exception {

        String password = "MyPassword123";

        // Generate password hash
        String hashedPassword =
                PasswordUtil.hashPassword(password);

        System.out.println("Password Hash Generated Successfully!");

        // Verify correct password
        boolean correctPassword =
                PasswordUtil.verifyPassword(
                        "MyPassword123", hashedPassword
                );

        System.out.println(
                "Correct Password: " + correctPassword
        );

        // Verify incorrect password
        boolean wrongPassword =
                PasswordUtil.verifyPassword(
                        "WrongPassword123", hashedPassword
                );

        System.out.println(
                "Wrong Password: " + wrongPassword
        );
    }
}
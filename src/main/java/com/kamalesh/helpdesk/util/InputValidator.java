package com.kamalesh.helpdesk.util;

import java.util.regex.Pattern;

public class InputValidator {

    private static final String EMAIL_REGEX =
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    public static boolean isValidEmail(String email) {

        if (email == null || email.trim().isEmpty()) {
            return false;
        }

        return Pattern.matches(EMAIL_REGEX, email);
    }

    public static boolean isNotEmpty(String value) {

        return value != null && !value.trim().isEmpty();
    }

    public static boolean isValidPassword(String password) {

        return password != null && password.length() >= 8;
    }
}
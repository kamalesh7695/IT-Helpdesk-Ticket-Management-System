package com.kamalesh.helpdesk;

import com.kamalesh.helpdesk.util.InputValidator;

public class InputValidatorTest {

    public static void main(String[] args) {

        System.out.println(
                "Valid Email: " +
                        InputValidator.isValidEmail("arun@gmail.com")
        );

        System.out.println(
                "Invalid Email: " +
                        InputValidator.isValidEmail("arun@gmail")
        );

        System.out.println(
                "Valid Password: " +
                        InputValidator.isValidPassword("Java12345")
        );

        System.out.println(
                "Invalid Password: " +
                        InputValidator.isValidPassword("123")
        );
    }
}
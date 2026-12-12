
package com.kamalesh.helpdesk.service;

import com.kamalesh.helpdesk.dao.EmployeeDAO;
import com.kamalesh.helpdesk.model.Employee;
import com.kamalesh.helpdesk.util.PasswordUtil;

import java.sql.SQLException;

public class EmployeeService {

    private final EmployeeDAO employeeDAO = new EmployeeDAO();

    // Employee Registration
    public boolean registerEmployee(Employee employee)
            throws SQLException {

        if (employee.getFullName() == null ||
                employee.getFullName().trim().isEmpty()) {
            throw new IllegalArgumentException("Full name is required.");
        }

        if (employee.getEmail() == null ||
                employee.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email is required.");
        }

        if (employee.getPasswordHash() == null ||
                employee.getPasswordHash().trim().isEmpty()) {
            throw new IllegalArgumentException("Password is required.");
        }

        return employeeDAO.registerEmployee(employee);
    }

    // Employee Login
    public Employee loginEmployee(String email, String password)
            throws SQLException {

        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email is required.");
        }

        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Password is required.");
        }

        Employee employee =
                employeeDAO.getEmployeeByEmail(email.trim());

        if (employee == null) {
            return null;
        }

        try {
            boolean passwordMatches =
                    PasswordUtil.verifyPassword(
                            password,
                            employee.getPasswordHash()
                    );

            if (passwordMatches) {
                return employee;
            }

            return null;

        } catch (Exception e) {
            throw new SQLException("Password verification failed.", e);
        }
    }
}

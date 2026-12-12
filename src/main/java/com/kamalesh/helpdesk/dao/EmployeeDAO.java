
package com.kamalesh.helpdesk.dao;

import com.kamalesh.helpdesk.config.DBConnection;
import com.kamalesh.helpdesk.model.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeDAO {

    // Employee Registration
    public boolean registerEmployee(Employee employee)
            throws SQLException {

        String sql = "INSERT INTO EMPLOYEES " +
                "(FULL_NAME, EMAIL, PASSWORD_HASH, DEPARTMENT) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, employee.getFullName());
            ps.setString(2, employee.getEmail());
            ps.setString(3, employee.getPasswordHash());
            ps.setString(4, employee.getDepartment());

            int rowsInserted = ps.executeUpdate();

            return rowsInserted > 0;
        }
    }

    // Find Employee by Email
    public Employee getEmployeeByEmail(String email)
            throws SQLException {

        String sql = "SELECT EMPLOYEE_ID, FULL_NAME, EMAIL, " +
                "PASSWORD_HASH, DEPARTMENT, CREATED_AT, ACCOUNT_STATUS " +
                "FROM EMPLOYEES WHERE EMAIL = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Employee employee = new Employee();

                    employee.setEmployeeId(rs.getInt("EMPLOYEE_ID"));
                    employee.setFullName(rs.getString("FULL_NAME"));
                    employee.setEmail(rs.getString("EMAIL"));
                    employee.setPasswordHash(rs.getString("PASSWORD_HASH"));
                    employee.setDepartment(rs.getString("DEPARTMENT"));
                    employee.setCreatedAt(rs.getTimestamp("CREATED_AT"));
                    employee.setAccountStatus(rs.getString("ACCOUNT_STATUS"));

                    return employee;
                }
            }
        }

        return null;
    }
}

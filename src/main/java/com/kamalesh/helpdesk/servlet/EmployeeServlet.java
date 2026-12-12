
package com.kamalesh.helpdesk.servlet;

import com.kamalesh.helpdesk.model.Employee;
import com.kamalesh.helpdesk.service.EmployeeService;
import com.kamalesh.helpdesk.util.InputValidator;
import com.kamalesh.helpdesk.util.PasswordUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/employee/register")
public class EmployeeServlet extends HttpServlet {

    private final EmployeeService employeeService =
            new EmployeeService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain;charset=UTF-8");

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String department = request.getParameter("department");

        try {

            // Validate employee details
            if (!InputValidator.isNotEmpty(fullName)) {
                throw new IllegalArgumentException(
                        "Full name is required."
                );
            }

            if (!InputValidator.isValidEmail(email)) {
                throw new IllegalArgumentException(
                        "Please enter a valid email."
                );
            }

            if (!InputValidator.isValidPassword(password)) {
                throw new IllegalArgumentException(
                        "Password must contain at least 8 characters."
                );
            }

            if (!InputValidator.isNotEmpty(department)) {
                throw new IllegalArgumentException(
                        "Please select a department."
                );
            }

            // Hash the password
            String hashedPassword =
                    PasswordUtil.hashPassword(password);

            // Create Employee object
            Employee employee = new Employee(
                    fullName.trim(),
                    email.trim(),
                    hashedPassword,
                    department.trim()
            );

            // Save employee into Oracle
            boolean registered =
                    employeeService.registerEmployee(employee);

            if (registered) {
                response.getWriter().println(
                        "Employee registered successfully!"
                );
            } else {
                response.setStatus(
                        HttpServletResponse.SC_INTERNAL_SERVER_ERROR
                );
                response.getWriter().println(
                        "Employee registration failed."
                );
            }

        } catch (IllegalArgumentException e) {

            response.setStatus(
                    HttpServletResponse.SC_BAD_REQUEST
            );

            response.getWriter().println(e.getMessage());

        } catch (SQLException e) {

            getServletContext().log(
                    "Employee registration database error", e
            );

            response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );

            response.getWriter().println(
                    "Database error. Registration could not be completed."
            );

        } catch (Exception e) {

            getServletContext().log(
                    "Employee registration error", e
            );

            response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );

            response.getWriter().println(
                    "Registration could not be completed."
            );
        }
    }
}

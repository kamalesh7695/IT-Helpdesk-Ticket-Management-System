
package com.kamalesh.helpdesk.servlet;

import com.kamalesh.helpdesk.model.Employee;
import com.kamalesh.helpdesk.service.EmployeeService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/employee/login")
public class EmployeeLoginServlet extends HttpServlet {

    private final EmployeeService employeeService =
            new EmployeeService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain;charset=UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {

            Employee employee =
                    employeeService.loginEmployee(email, password);

            if (employee != null) {

                HttpSession session = request.getSession();

                session.setAttribute("employeeId",
                        employee.getEmployeeId());

                session.setAttribute("employeeName",
                        employee.getFullName());

                session.setAttribute("employeeEmail",
                        employee.getEmail());

                response.sendRedirect(
                        request.getContextPath() + "/employee-dashboard.html"
                );

            } else {

                response.setStatus(
                        HttpServletResponse.SC_UNAUTHORIZED
                );

                response.getWriter().println(
                        "Invalid email or password."
                );
            }

        } catch (IllegalArgumentException e) {

            response.setStatus(
                    HttpServletResponse.SC_BAD_REQUEST
            );

            response.getWriter().println(e.getMessage());

        } catch (SQLException e) {

            getServletContext().log(
                    "Employee login database error", e
            );

            response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );

            response.getWriter().println(
                    "Database error. Login could not be completed."
            );
        }
    }
}

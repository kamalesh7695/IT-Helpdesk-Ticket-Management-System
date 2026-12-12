package com.kamalesh.helpdesk.servlet;

import com.kamalesh.helpdesk.model.Admin;
import com.kamalesh.helpdesk.service.AdminService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/admin/details")
public class AdminServlet extends HttpServlet {

    private final AdminService adminService =
            new AdminService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");

        try {
            Admin admin = adminService.getAdminByEmail(email);

            response.setContentType("text/plain");

            if (admin != null) {
                response.getWriter().println(
                        "Admin Name: " + admin.getFullName()
                );
                response.getWriter().println(
                        "Role: " + admin.getRole()
                );
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                response.getWriter().println("Admin not found.");
            }

        } catch (IllegalArgumentException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println(e.getMessage());

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
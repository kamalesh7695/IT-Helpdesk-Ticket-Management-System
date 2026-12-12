package com.kamalesh.helpdesk.servlet;

import com.kamalesh.helpdesk.model.Admin;
import com.kamalesh.helpdesk.service.AdminService;
import com.kamalesh.helpdesk.util.PasswordUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/admin/login")
public class AdminLoginServlet extends HttpServlet {

    private final AdminService adminService = new AdminService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || password == null
                || email.trim().isEmpty() || password.isEmpty()) {
            response.sendRedirect(
                    request.getContextPath() + "/admin-login.html?error=invalid"
            );
            return;
        }

        try {
            Admin admin = adminService.getAdminByEmail(email.trim());

            if (admin == null
                    || admin.getAccountStatus() == null
                    || !admin.getAccountStatus().equalsIgnoreCase("ACTIVE")
                    || admin.getPasswordHash() == null
                    || !PasswordUtil.verifyPassword(
                    password, admin.getPasswordHash())) {

                response.sendRedirect(
                        request.getContextPath() + "/admin-login.html?error=invalid"
                );
                return;
            }

            String role = admin.getRole();

            if (role == null
                    || !(role.equalsIgnoreCase("ADMIN")
                    || role.equalsIgnoreCase("SUPPORT_STAFF"))) {

                response.sendRedirect(
                        request.getContextPath() + "/admin-login.html?error=invalid"
                );
                return;
            }

            HttpSession oldSession = request.getSession(false);

            if (oldSession != null) {
                oldSession.invalidate();
            }

            HttpSession session = request.getSession(true);
            session.setAttribute("adminId", admin.getAdminId());
            session.setAttribute("adminName", admin.getFullName());
            session.setAttribute("adminEmail", admin.getEmail());
            session.setAttribute("adminRole", admin.getRole());
            session.setMaxInactiveInterval(30 * 60);

            response.sendRedirect(
                    request.getContextPath() + "/admin-dashboard.html"
            );

        } catch (Exception e) {
            throw new ServletException("Unable to process admin login.", e);
        }
    }
}
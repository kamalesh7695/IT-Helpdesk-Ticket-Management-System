
package com.kamalesh.helpdesk.servlet;

import com.kamalesh.helpdesk.service.AdminTicketService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/admin/ticket/assign")
public class AdminTicketAssignServlet extends HttpServlet {

    private final AdminTicketService service = new AdminTicketService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String context = request.getContextPath();

        try {
            HttpSession session = request.getSession(false);

            int adminId = (Integer) session.getAttribute("adminId");
            int ticketId = Integer.parseInt(
                    request.getParameter("ticketId")
            );

            String selectedAdmin = request.getParameter("adminId");
            Integer assignedAdminId = null;

            if (selectedAdmin != null && !selectedAdmin.trim().isEmpty()) {
                assignedAdminId = Integer.parseInt(selectedAdmin);
            }

            service.assignTicket(
                    ticketId, assignedAdminId, adminId
            );

            response.sendRedirect(
                    context + "/admin/ticket/details?ticketId="
                            + ticketId + "&success=assigned"
            );

        } catch (Exception e) {
            response.sendRedirect(
                    context + "/admin/tickets?error=assignment"
            );
        }
    }
}

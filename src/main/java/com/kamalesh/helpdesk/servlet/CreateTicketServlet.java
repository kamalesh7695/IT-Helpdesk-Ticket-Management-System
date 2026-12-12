
package com.kamalesh.helpdesk.servlet;

import com.kamalesh.helpdesk.model.Ticket;
import com.kamalesh.helpdesk.service.TicketService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/employee/ticket/create")
public class CreateTicketServlet extends HttpServlet {

    private final TicketService ticketService = new TicketService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("employeeId") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/employee-login.html"
            );
            return;
        }

        try {
            int employeeId =
                    (Integer) session.getAttribute("employeeId");

            String categoryValue =
                    request.getParameter("categoryId");

            String subject =
                    request.getParameter("subject");

            String description =
                    request.getParameter("description");

            String priority =
                    request.getParameter("priority");

            int categoryId = Integer.parseInt(categoryValue);

            Ticket ticket = new Ticket(
                    employeeId,
                    categoryId,
                    subject,
                    description,
                    priority
            );

            ticketService.createTicket(ticket);

            response.sendRedirect(
                    request.getContextPath() +
                            "/employee/tickets?success=created"
            );

        } catch (IllegalArgumentException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    e.getMessage()
            );

        } catch (SQLException e) {

            getServletContext().log(
                    "Ticket creation database error", e
            );

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to create ticket. Please try again."
            );
        }
    }
}


package com.kamalesh.helpdesk.servlet;

import com.kamalesh.helpdesk.service.TicketService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/employee/ticket/update")
public class UpdateTicketServlet extends HttpServlet {

    private final TicketService ticketService = new TicketService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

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

            String ticketIdValue =
                    request.getParameter("ticketId");

            if (ticketIdValue == null ||
                    ticketIdValue.trim().isEmpty()) {

                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Ticket ID is required."
                );
                return;
            }

            int ticketId = Integer.parseInt(ticketIdValue);

            ticketService.cancelTicket(ticketId, employeeId);

            response.sendRedirect(
                    request.getContextPath() +
                            "/employee/tickets?success=cancelled"
            );

        } catch (IllegalArgumentException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    e.getMessage()
            );

        } catch (SQLException e) {

            getServletContext().log(
                    "Ticket update database error", e
            );

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to update ticket."
            );
        }
    }
}

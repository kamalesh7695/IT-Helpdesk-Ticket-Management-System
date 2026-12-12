package com.kamalesh.helpdesk.servlet;

import com.kamalesh.helpdesk.model.Ticket;
import com.kamalesh.helpdesk.service.TicketCommentService;
import com.kamalesh.helpdesk.service.TicketService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/ticket/comments")
public class TicketCommentServlet extends HttpServlet {

    private final TicketCommentService commentService =
            new TicketCommentService();

    private final TicketService ticketService =
            new TicketService();

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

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

            String commentText =
                    request.getParameter("commentText");

            if (ticketIdValue == null ||
                    ticketIdValue.trim().isEmpty()) {

                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Ticket ID is required."
                );
                return;
            }

            int ticketId = Integer.parseInt(ticketIdValue);

            // Check ticket ownership
            Ticket ticket = ticketService.getTicketById(ticketId);

            if (ticket == null ||
                    ticket.getEmployeeId() != employeeId) {

                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Ticket not found."
                );
                return;
            }

            commentService.addEmployeeComment(
                    ticketId,
                    employeeId,
                    commentText
            );

            response.sendRedirect(
                    request.getContextPath()
                            + "/employee/ticket/details?ticketId="
                            + ticketId
                            + "&success=comment"
            );

        } catch (IllegalArgumentException e) {

            response.sendRedirect(
                    request.getContextPath()
                            + "/employee/ticket/details?ticketId="
                            + request.getParameter("ticketId")
                            + "&error=comment"
            );

        } catch (SQLException e) {

            getServletContext().log(
                    "Ticket comment database error", e
            );

            throw new ServletException(e);
        }
    }
}
package com.kamalesh.helpdesk.servlet;

import com.kamalesh.helpdesk.model.Ticket;
import com.kamalesh.helpdesk.service.TicketService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/ticket/details")
public class TicketServlet extends HttpServlet {

    private final TicketService ticketService =
            new TicketService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int ticketId = Integer.parseInt(
                    request.getParameter("ticketId")
            );

            Ticket ticket =
                    ticketService.getTicketById(ticketId);

            response.setContentType("text/plain");

            if (ticket != null) {
                response.getWriter().println(
                        "Ticket ID: " + ticket.getTicketId()
                );
                response.getWriter().println(
                        "Subject: " + ticket.getSubject()
                );
                response.getWriter().println(
                        "Status: " + ticket.getStatus()
                );
                response.getWriter().println(
                        "Priority: " + ticket.getPriority()
                );
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                response.getWriter().println("Ticket not found.");
            }

        } catch (IllegalArgumentException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println("Invalid ticket ID.");

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
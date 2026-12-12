package com.kamalesh.helpdesk.servlet;

import com.kamalesh.helpdesk.model.Ticket;
import com.kamalesh.helpdesk.model.TicketComment;
import com.kamalesh.helpdesk.model.TicketHistory;
import com.kamalesh.helpdesk.service.TicketCommentService;
import com.kamalesh.helpdesk.service.TicketHistoryService;
import com.kamalesh.helpdesk.service.TicketService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/employee/ticket/details")
public class TicketDetailsServlet extends HttpServlet {

    private final TicketService ticketService =
            new TicketService();

    private final TicketCommentService commentService =
            new TicketCommentService();

    private final TicketHistoryService historyService =
            new TicketHistoryService();

    @Override
    protected void doGet(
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

            if (ticketIdValue == null ||
                    ticketIdValue.trim().isEmpty()) {

                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Ticket ID is required."
                );
                return;
            }

            int ticketId = Integer.parseInt(ticketIdValue);

            Ticket ticket =
                    ticketService.getTicketById(ticketId);

            // Verify ticket ownership
            if (ticket == null ||
                    ticket.getEmployeeId() != employeeId) {

                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Ticket not found."
                );
                return;
            }

            List<TicketComment> comments =
                    commentService.getCommentsByTicketId(ticketId);

            List<TicketHistory> historyList =
                    historyService.getHistoryByTicketId(ticketId);

            request.setAttribute("ticket", ticket);
            request.setAttribute("comments", comments);
            request.setAttribute("historyList", historyList);

            request.getRequestDispatcher(
                    "/ticket-details.jsp"
            ).forward(request, response);

        } catch (IllegalArgumentException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid ticket ID."
            );

        } catch (SQLException e) {

            getServletContext().log(
                    "Ticket details database error", e
            );

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to load ticket details."
            );
        }
    }
}
package com.kamalesh.helpdesk.servlet;

import com.kamalesh.helpdesk.model.TicketHistory;
import com.kamalesh.helpdesk.service.TicketHistoryService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/ticket/history")
public class TicketHistoryServlet extends HttpServlet {

    private final TicketHistoryService historyService =
            new TicketHistoryService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int ticketId = Integer.parseInt(
                    request.getParameter("ticketId")
            );

            List<TicketHistory> historyList =
                    historyService.getHistoryByTicketId(ticketId);

            response.setContentType("text/plain");

            for (TicketHistory history : historyList) {
                response.getWriter().println(
                        "Old Status: " + history.getOldStatus()
                );
                response.getWriter().println(
                        "New Status: " + history.getNewStatus()
                );
                response.getWriter().println(
                        "Change Note: " + history.getChangeNote()
                );
                response.getWriter().println("--------------------");
            }

        } catch (IllegalArgumentException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println("Invalid ticket ID.");

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}

package com.kamalesh.helpdesk.servlet;

import com.kamalesh.helpdesk.service.AdminTicketService;
import com.kamalesh.helpdesk.dao.TicketHistoryDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin/ticket/details")
public class AdminTicketDetailsServlet extends HttpServlet {

    private final AdminTicketService service = new AdminTicketService();
    private final TicketHistoryDAO historyDAO = new TicketHistoryDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int ticketId = Integer.parseInt(
                    request.getParameter("ticketId")
            );

            request.setAttribute(
                    "ticket", service.getTicketById(ticketId)
            );

            if (request.getAttribute("ticket") == null) {
                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Ticket not found."
                );
                return;
            }

            request.setAttribute(
                    "admins", service.getActiveAdmins()
            );

            request.setAttribute(
                    "historyList",
                    historyDAO.getHistoryByTicketId(ticketId)
            );

            request.getRequestDispatcher("/admin-ticket-details.jsp")
                    .forward(request, response);

        } catch (NumberFormatException e) {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid ticket ID."
            );

        } catch (Exception e) {
            throw new ServletException(
                    "Unable to load ticket details.", e
            );
        }
    }
}


package com.kamalesh.helpdesk.servlet;

import com.kamalesh.helpdesk.service.AdminTicketService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin/tickets")
public class AdminTicketsServlet extends HttpServlet {

    private final AdminTicketService service = new AdminTicketService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            request.setAttribute("tickets", service.getAllTickets());

            request.getRequestDispatcher("/admin-tickets.jsp")
                    .forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Unable to load admin tickets.", e);
        }
    }
}

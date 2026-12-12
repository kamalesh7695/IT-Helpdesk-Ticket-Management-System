
package com.kamalesh.helpdesk.servlet;

import com.kamalesh.helpdesk.dao.TicketDAO;
import com.kamalesh.helpdesk.model.Ticket;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/employee/tickets")
public class MyTicketsServlet extends HttpServlet {

    private final TicketDAO ticketDAO = new TicketDAO();

    @Override
    protected void doGet(HttpServletRequest request,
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

        response.setHeader(
                "Cache-Control",
                "no-cache, no-store, must-revalidate"
        );

        try {

            int employeeId =
                    (Integer) session.getAttribute("employeeId");

            List<Ticket> tickets =
                    ticketDAO.getTicketsByEmployeeId(employeeId);

            request.setAttribute("tickets", tickets);

            request.getRequestDispatcher(
                    "/my-tickets.jsp"
            ).forward(request, response);

        } catch (SQLException e) {

            getServletContext().log(
                    "Unable to load employee tickets", e
            );

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to load tickets."
            );
        }
    }
}

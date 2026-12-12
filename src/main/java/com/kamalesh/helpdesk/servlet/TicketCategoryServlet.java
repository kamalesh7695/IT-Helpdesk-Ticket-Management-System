
package com.kamalesh.helpdesk.servlet;

import com.kamalesh.helpdesk.model.TicketCategory;
import com.kamalesh.helpdesk.service.TicketCategoryService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/ticket/categories")
public class TicketCategoryServlet extends HttpServlet {

    private final TicketCategoryService categoryService =
            new TicketCategoryService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("employeeId") == null) {
            response.sendError(
                    HttpServletResponse.SC_UNAUTHORIZED,
                    "Please log in."
            );
            return;
        }

        response.setContentType("text/plain;charset=UTF-8");

        try {
            List<TicketCategory> categories =
                    categoryService.getAllCategories();

            for (TicketCategory category : categories) {
                response.getWriter().println(
                        category.getCategoryId() + "|" +
                                category.getCategoryName()
                );
            }

        } catch (SQLException e) {
            getServletContext().log(
                    "Unable to load ticket categories", e
            );

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to load categories."
            );
        }
    }
}


package com.kamalesh.helpdesk.service;

import com.kamalesh.helpdesk.dao.TicketDAO;
import com.kamalesh.helpdesk.dao.TicketCategoryDAO;
import com.kamalesh.helpdesk.model.Ticket;
import com.kamalesh.helpdesk.model.TicketCategory;

import java.sql.SQLException;
import java.util.List;

public class TicketService {

    private final TicketDAO ticketDAO = new TicketDAO();

    private final TicketCategoryDAO categoryDAO =
            new TicketCategoryDAO();

    public Ticket getTicketById(int ticketId)
            throws SQLException {

        if (ticketId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid ticket ID."
            );
        }

        return ticketDAO.getTicketById(ticketId);
    }

    public void createTicket(Ticket ticket)
            throws SQLException {

        if (ticket == null) {
            throw new IllegalArgumentException(
                    "Ticket cannot be empty."
            );
        }

        if (ticket.getEmployeeId() <= 0) {
            throw new IllegalArgumentException(
                    "Invalid employee ID."
            );
        }

        if (ticket.getCategoryId() <= 0) {
            throw new IllegalArgumentException(
                    "Please select a valid category."
            );
        }

        if (ticket.getSubject() == null ||
                ticket.getSubject().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Subject is required."
            );
        }

        if (ticket.getSubject().trim().length() > 200) {
            throw new IllegalArgumentException(
                    "Subject cannot exceed 200 characters."
            );
        }

        if (ticket.getDescription() == null ||
                ticket.getDescription().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Description is required."
            );
        }

        if (!"LOW".equals(ticket.getPriority()) &&
                !"MEDIUM".equals(ticket.getPriority()) &&
                !"HIGH".equals(ticket.getPriority())) {
            throw new IllegalArgumentException(
                    "Invalid priority."
            );
        }

        // Check whether the selected category is active.
        List<TicketCategory> categories =
                categoryDAO.getAllCategories();

        boolean validCategory = categories.stream()
                .anyMatch(category ->
                        category.getCategoryId() ==
                                ticket.getCategoryId()
                );

        if (!validCategory) {
            throw new IllegalArgumentException(
                    "Selected category is not available."
            );
        }

        ticketDAO.createTicket(ticket);
    }

    public void cancelTicket(int ticketId, int employeeId)
            throws SQLException {

        if (ticketId <= 0 || employeeId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid ticket or employee ID."
            );
        }

        Ticket ticket = ticketDAO.getTicketById(ticketId);

        if (ticket == null ||
                ticket.getEmployeeId() != employeeId) {
            throw new IllegalArgumentException(
                    "Ticket not found."
            );
        }

        if (!"OPEN".equals(ticket.getStatus())) {
            throw new IllegalArgumentException(
                    "Only open tickets can be cancelled."
            );
        }

        ticketDAO.cancelTicket(ticketId, employeeId);
    }
}

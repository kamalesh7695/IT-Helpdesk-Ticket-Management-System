
package com.kamalesh.helpdesk.service;

import com.kamalesh.helpdesk.dao.AdminTicketDAO;
import com.kamalesh.helpdesk.model.Admin;
import com.kamalesh.helpdesk.model.Ticket;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

public class AdminTicketService {

    private final AdminTicketDAO dao = new AdminTicketDAO();

    private static final List<String> STATUSES =
            Arrays.asList("OPEN", "IN_PROGRESS", "RESOLVED", "CLOSED");

    private static final List<String> PRIORITIES =
            Arrays.asList("LOW", "MEDIUM", "HIGH", "URGENT");

    public List<Ticket> getAllTickets() throws SQLException {
        return dao.getAllTickets();
    }

    public Ticket getTicketById(int ticketId) throws SQLException {
        if (ticketId <= 0) {
            throw new IllegalArgumentException("Invalid ticket ID.");
        }

        return dao.getTicketById(ticketId);
    }

    public List<Admin> getActiveAdmins() throws SQLException {
        return dao.getActiveAdmins();
    }

    public void assignTicket(int ticketId, Integer adminId,
                             int changedByAdminId) throws SQLException {

        if (ticketId <= 0 || changedByAdminId <= 0
                || (adminId != null && adminId <= 0)) {
            throw new IllegalArgumentException("Invalid assignment details.");
        }

        dao.assignTicket(ticketId, adminId, changedByAdminId);
    }

    public void updateTicket(int ticketId, String status,
                             String priority, int changedByAdminId)
            throws SQLException {

        if (ticketId <= 0 || changedByAdminId <= 0) {
            throw new IllegalArgumentException("Invalid ticket details.");
        }

        if (status == null || !STATUSES.contains(status)) {
            throw new IllegalArgumentException("Invalid ticket status.");
        }

        if (priority == null || !PRIORITIES.contains(priority)) {
            throw new IllegalArgumentException("Invalid ticket priority.");
        }

        dao.updateTicket(ticketId, status, priority, changedByAdminId);
    }
}

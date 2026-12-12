
package com.kamalesh.helpdesk.dao;

import com.kamalesh.helpdesk.config.DBConnection;
import com.kamalesh.helpdesk.model.Ticket;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {

    public Ticket getTicketById(int ticketId) throws SQLException {

        String sql = "SELECT t.*, c.CATEGORY_NAME " +
                "FROM TICKETS t " +
                "LEFT JOIN TICKET_CATEGORIES c " +
                "ON t.CATEGORY_ID = c.CATEGORY_ID " +
                "WHERE t.TICKET_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ticketId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapTicket(rs);
                }
            }
        }

        return null;
    }

    // Create ticket and record initial history
    public void createTicket(Ticket ticket) throws SQLException {

        String ticketSql = "INSERT INTO TICKETS " +
                "(EMPLOYEE_ID, CATEGORY_ID, SUBJECT, DESCRIPTION, PRIORITY, STATUS) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        String historySql = "INSERT INTO TICKET_HISTORY " +
                "(TICKET_ID, CHANGED_BY_EMPLOYEE_ID, CHANGED_BY_ADMIN_ID, " +
                "OLD_STATUS, NEW_STATUS, OLD_ASSIGNED_ADMIN_ID, " +
                "NEW_ASSIGNED_ADMIN_ID, CHANGE_NOTE, CHANGED_AT) " +
                "VALUES (?, ?, NULL, NULL, 'OPEN', NULL, NULL, ?, CURRENT_TIMESTAMP)";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                int generatedTicketId;

                // Explicitly request the numeric TICKET_ID column
                try (PreparedStatement ps = con.prepareStatement(
                        ticketSql, new String[]{"TICKET_ID"})) {

                    ps.setInt(1, ticket.getEmployeeId());
                    ps.setInt(2, ticket.getCategoryId());
                    ps.setString(3, ticket.getSubject());
                    ps.setString(4, ticket.getDescription());
                    ps.setString(5, ticket.getPriority());
                    ps.setString(6, "OPEN");

                    ps.executeUpdate();

                    try (ResultSet keys = ps.getGeneratedKeys()) {

                        if (!keys.next()) {
                            throw new SQLException(
                                    "Ticket ID could not be generated."
                            );
                        }

                        // Read generated ID by column position
                        generatedTicketId = keys.getInt(1);
                    }
                }

                // Record initial ticket history
                try (PreparedStatement ps = con.prepareStatement(historySql)) {

                    ps.setInt(1, generatedTicketId);
                    ps.setInt(2, ticket.getEmployeeId());
                    ps.setString(3, "Ticket created by employee.");

                    ps.executeUpdate();
                }

                con.commit();

            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    // Cancel ticket and record history
    public void cancelTicket(int ticketId, int employeeId)
            throws SQLException {

        String lockSql = "SELECT STATUS, ASSIGNED_ADMIN_ID " +
                "FROM TICKETS " +
                "WHERE TICKET_ID = ? AND EMPLOYEE_ID = ? " +
                "FOR UPDATE";

        String updateSql = "UPDATE TICKETS " +
                "SET STATUS = 'CANCELLED', UPDATED_AT = CURRENT_TIMESTAMP " +
                "WHERE TICKET_ID = ? " +
                "AND EMPLOYEE_ID = ? " +
                "AND STATUS = 'OPEN'";

        String historySql = "INSERT INTO TICKET_HISTORY " +
                "(TICKET_ID, CHANGED_BY_EMPLOYEE_ID, CHANGED_BY_ADMIN_ID, " +
                "OLD_STATUS, NEW_STATUS, OLD_ASSIGNED_ADMIN_ID, " +
                "NEW_ASSIGNED_ADMIN_ID, CHANGE_NOTE, CHANGED_AT) " +
                "VALUES (?, ?, NULL, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP)";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                String oldStatus;
                Integer assignedAdminId;

                try (PreparedStatement ps = con.prepareStatement(lockSql)) {

                    ps.setInt(1, ticketId);
                    ps.setInt(2, employeeId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            throw new SQLException(
                                    "Ticket not found or does not belong to this employee."
                            );
                        }

                        oldStatus = rs.getString("STATUS");

                        int adminId = rs.getInt("ASSIGNED_ADMIN_ID");
                        assignedAdminId = rs.wasNull() ? null : adminId;
                    }
                }

                if (!"OPEN".equalsIgnoreCase(oldStatus)) {
                    throw new SQLException(
                            "Only OPEN tickets can be cancelled."
                    );
                }

                try (PreparedStatement ps = con.prepareStatement(updateSql)) {

                    ps.setInt(1, ticketId);
                    ps.setInt(2, employeeId);

                    if (ps.executeUpdate() != 1) {
                        throw new SQLException(
                                "Ticket could not be cancelled."
                        );
                    }
                }

                try (PreparedStatement ps = con.prepareStatement(historySql)) {

                    ps.setInt(1, ticketId);
                    ps.setInt(2, employeeId);
                    ps.setString(3, oldStatus);
                    ps.setString(4, "CANCELLED");

                    if (assignedAdminId == null) {
                        ps.setNull(5, Types.INTEGER);
                        ps.setNull(6, Types.INTEGER);
                    } else {
                        ps.setInt(5, assignedAdminId);
                        ps.setInt(6, assignedAdminId);
                    }

                    ps.setString(7, "Ticket cancelled by employee.");

                    ps.executeUpdate();
                }

                con.commit();

            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    // Get employee tickets
    public List<Ticket> getTicketsByEmployeeId(int employeeId)
            throws SQLException {

        String sql = "SELECT t.*, c.CATEGORY_NAME " +
                "FROM TICKETS t " +
                "LEFT JOIN TICKET_CATEGORIES c " +
                "ON t.CATEGORY_ID = c.CATEGORY_ID " +
                "WHERE t.EMPLOYEE_ID = ? " +
                "ORDER BY t.CREATED_AT DESC";

        List<Ticket> tickets = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    tickets.add(mapTicket(rs));
                }
            }
        }

        return tickets;
    }

    // Map database record to Ticket object
    private Ticket mapTicket(ResultSet rs) throws SQLException {

        Ticket ticket = new Ticket();

        ticket.setTicketId(rs.getInt("TICKET_ID"));
        ticket.setEmployeeId(rs.getInt("EMPLOYEE_ID"));
        ticket.setCategoryId(rs.getInt("CATEGORY_ID"));

        int adminId = rs.getInt("ASSIGNED_ADMIN_ID");

        ticket.setAssignedAdminId(
                rs.wasNull() ? null : adminId
        );

        ticket.setCategoryName(rs.getString("CATEGORY_NAME"));
        ticket.setSubject(rs.getString("SUBJECT"));
        ticket.setDescription(rs.getString("DESCRIPTION"));
        ticket.setPriority(rs.getString("PRIORITY"));
        ticket.setStatus(rs.getString("STATUS"));
        ticket.setCreatedAt(rs.getTimestamp("CREATED_AT"));
        ticket.setUpdatedAt(rs.getTimestamp("UPDATED_AT"));

        return ticket;
    }
}

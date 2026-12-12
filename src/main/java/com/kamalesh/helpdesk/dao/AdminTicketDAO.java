
package com.kamalesh.helpdesk.dao;

import com.kamalesh.helpdesk.config.DBConnection;
import com.kamalesh.helpdesk.model.Admin;
import com.kamalesh.helpdesk.model.Ticket;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminTicketDAO {

    public List<Ticket> getAllTickets() throws SQLException {
        String sql =
                "SELECT t.*, c.CATEGORY_NAME " +
                        "FROM TICKETS t " +
                        "LEFT JOIN TICKET_CATEGORIES c " +
                        "ON t.CATEGORY_ID = c.CATEGORY_ID " +
                        "ORDER BY t.CREATED_AT DESC";

        List<Ticket> tickets = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                tickets.add(mapTicket(rs));
            }
        }

        return tickets;
    }

    public Ticket getTicketById(int ticketId) throws SQLException {
        String sql =
                "SELECT t.*, c.CATEGORY_NAME " +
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

    public List<Admin> getActiveAdmins() throws SQLException {
        String sql =
                "SELECT ADMIN_ID, FULL_NAME, EMAIL, ROLE, " +
                        "CREATED_AT, ACCOUNT_STATUS " +
                        "FROM ADMINS " +
                        "WHERE ACCOUNT_STATUS = 'ACTIVE' " +
                        "ORDER BY FULL_NAME";

        List<Admin> admins = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Admin admin = new Admin();

                admin.setAdminId(rs.getInt("ADMIN_ID"));
                admin.setFullName(rs.getString("FULL_NAME"));
                admin.setEmail(rs.getString("EMAIL"));
                admin.setRole(rs.getString("ROLE"));
                admin.setCreatedAt(rs.getTimestamp("CREATED_AT"));
                admin.setAccountStatus(rs.getString("ACCOUNT_STATUS"));

                admins.add(admin);
            }
        }

        return admins;
    }

    public void assignTicket(int ticketId, Integer newAdminId,
                             int changedByAdminId) throws SQLException {

        String selectSql =
                "SELECT STATUS, ASSIGNED_ADMIN_ID " +
                        "FROM TICKETS WHERE TICKET_ID = ? FOR UPDATE";

        String updateSql =
                "UPDATE TICKETS SET ASSIGNED_ADMIN_ID = ?, " +
                        "UPDATED_AT = SYSTIMESTAMP WHERE TICKET_ID = ?";

        String activeAdminSql =
                "SELECT COUNT(*) FROM ADMINS " +
                        "WHERE ADMIN_ID = ? AND ACCOUNT_STATUS = 'ACTIVE'";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            try {
                String oldStatus;
                Integer oldAdminId;

                try (PreparedStatement ps =
                             con.prepareStatement(selectSql)) {

                    ps.setInt(1, ticketId);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            throw new SQLException("Ticket not found.");
                        }

                        oldStatus = rs.getString("STATUS");

                        int value = rs.getInt("ASSIGNED_ADMIN_ID");
                        oldAdminId = rs.wasNull() ? null : value;
                    }
                }

                if (newAdminId != null) {
                    try (PreparedStatement ps =
                                 con.prepareStatement(activeAdminSql)) {

                        ps.setInt(1, newAdminId);

                        try (ResultSet rs = ps.executeQuery()) {
                            rs.next();

                            if (rs.getInt(1) != 1) {
                                throw new SQLException(
                                        "Selected admin is not active."
                                );
                            }
                        }
                    }
                }

                if (java.util.Objects.equals(oldAdminId, newAdminId)) {
                    throw new SQLException(
                            "Ticket is already assigned to this admin."
                    );
                }

                try (PreparedStatement ps =
                             con.prepareStatement(updateSql)) {

                    if (newAdminId == null) {
                        ps.setNull(1, Types.INTEGER);
                    } else {
                        ps.setInt(1, newAdminId);
                    }

                    ps.setInt(2, ticketId);
                    ps.executeUpdate();
                }

                insertHistory(
                        con,
                        ticketId,
                        changedByAdminId,
                        oldStatus,
                        oldStatus,
                        oldAdminId,
                        newAdminId,
                        newAdminId == null
                                ? "Ticket unassigned by admin."
                                : "Ticket assignment changed by admin."
                );

                con.commit();

            } catch (Exception e) {
                con.rollback();

                if (e instanceof SQLException) {
                    throw (SQLException) e;
                }

                throw new SQLException("Unable to assign ticket.", e);

            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    public void updateTicket(int ticketId, String newStatus,
                             String newPriority,
                             int changedByAdminId) throws SQLException {

        String selectSql =
                "SELECT STATUS, PRIORITY, ASSIGNED_ADMIN_ID " +
                        "FROM TICKETS WHERE TICKET_ID = ? FOR UPDATE";

        String updateSql =
                "UPDATE TICKETS SET STATUS = ?, PRIORITY = ?, " +
                        "UPDATED_AT = SYSTIMESTAMP WHERE TICKET_ID = ?";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            try {
                String oldStatus;
                String oldPriority;
                Integer assignedAdminId;

                try (PreparedStatement ps =
                             con.prepareStatement(selectSql)) {

                    ps.setInt(1, ticketId);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            throw new SQLException("Ticket not found.");
                        }

                        oldStatus = rs.getString("STATUS");
                        oldPriority = rs.getString("PRIORITY");

                        int value = rs.getInt("ASSIGNED_ADMIN_ID");
                        assignedAdminId = rs.wasNull() ? null : value;
                    }
                }

                if (oldStatus.equals(newStatus)
                        && oldPriority.equals(newPriority)) {
                    throw new SQLException(
                            "No changes were made to this ticket."
                    );
                }

                try (PreparedStatement ps =
                             con.prepareStatement(updateSql)) {

                    ps.setString(1, newStatus);
                    ps.setString(2, newPriority);
                    ps.setInt(3, ticketId);

                    ps.executeUpdate();
                }

                String note =
                        "Ticket updated by admin. Priority changed from "
                                + oldPriority + " to " + newPriority + ".";

                if (!oldStatus.equals(newStatus)) {
                    note += " Status changed from "
                            + oldStatus + " to " + newStatus + ".";
                }

                insertHistory(
                        con,
                        ticketId,
                        changedByAdminId,
                        oldStatus,
                        newStatus,
                        assignedAdminId,
                        assignedAdminId,
                        note
                );

                con.commit();

            } catch (Exception e) {
                con.rollback();

                if (e instanceof SQLException) {
                    throw (SQLException) e;
                }

                throw new SQLException("Unable to update ticket.", e);

            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    private void insertHistory(Connection con, int ticketId,
                               int adminId, String oldStatus,
                               String newStatus, Integer oldAdminId,
                               Integer newAdminId, String note)
            throws SQLException {

        String sql =
                "INSERT INTO TICKET_HISTORY " +
                        "(TICKET_ID, CHANGED_BY_ADMIN_ID, OLD_STATUS, NEW_STATUS, " +
                        "OLD_ASSIGNED_ADMIN_ID, NEW_ASSIGNED_ADMIN_ID, CHANGE_NOTE) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, ticketId);
            ps.setInt(2, adminId);
            ps.setString(3, oldStatus);
            ps.setString(4, newStatus);

            if (oldAdminId == null) {
                ps.setNull(5, Types.INTEGER);
            } else {
                ps.setInt(5, oldAdminId);
            }

            if (newAdminId == null) {
                ps.setNull(6, Types.INTEGER);
            } else {
                ps.setInt(6, newAdminId);
            }

            ps.setString(7, note);
            ps.executeUpdate();
        }
    }

    private Ticket mapTicket(ResultSet rs) throws SQLException {
        Ticket ticket = new Ticket();

        ticket.setTicketId(rs.getInt("TICKET_ID"));
        ticket.setEmployeeId(rs.getInt("EMPLOYEE_ID"));
        ticket.setCategoryId(rs.getInt("CATEGORY_ID"));

        int assignedId = rs.getInt("ASSIGNED_ADMIN_ID");
        ticket.setAssignedAdminId(
                rs.wasNull() ? null : assignedId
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

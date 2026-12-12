package com.kamalesh.helpdesk.dao;

import com.kamalesh.helpdesk.config.DBConnection;
import com.kamalesh.helpdesk.model.TicketHistory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TicketHistoryDAO {

    public List<TicketHistory> getHistoryByTicketId(int ticketId)
            throws SQLException {

        String sql = "SELECT * FROM TICKET_HISTORY " +
                "WHERE TICKET_ID = ? ORDER BY CHANGED_AT";

        List<TicketHistory> historyList = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ticketId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    TicketHistory history = new TicketHistory();

                    history.setHistoryId(rs.getInt("HISTORY_ID"));
                    history.setTicketId(rs.getInt("TICKET_ID"));

                    int employeeId = rs.getInt("CHANGED_BY_EMPLOYEE_ID");
                    history.setChangedByEmployeeId(
                            rs.wasNull() ? null : employeeId
                    );

                    int adminId = rs.getInt("CHANGED_BY_ADMIN_ID");
                    history.setChangedByAdminId(
                            rs.wasNull() ? null : adminId
                    );

                    history.setOldStatus(rs.getString("OLD_STATUS"));
                    history.setNewStatus(rs.getString("NEW_STATUS"));

                    int oldAdminId = rs.getInt("OLD_ASSIGNED_ADMIN_ID");
                    history.setOldAssignedAdminId(
                            rs.wasNull() ? null : oldAdminId
                    );

                    int newAdminId = rs.getInt("NEW_ASSIGNED_ADMIN_ID");
                    history.setNewAssignedAdminId(
                            rs.wasNull() ? null : newAdminId
                    );

                    history.setChangeNote(rs.getString("CHANGE_NOTE"));
                    history.setChangedAt(rs.getTimestamp("CHANGED_AT"));

                    historyList.add(history);
                }
            }
        }

        return historyList;
    }
}
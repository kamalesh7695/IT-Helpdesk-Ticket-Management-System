package com.kamalesh.helpdesk.dao;

import com.kamalesh.helpdesk.config.DBConnection;
import com.kamalesh.helpdesk.model.TicketComment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TicketCommentDAO {

    public List<TicketComment> getCommentsByTicketId(int ticketId)
            throws SQLException {

        String sql = "SELECT * FROM TICKET_COMMENTS " +
                "WHERE TICKET_ID = ? ORDER BY CREATED_AT";

        List<TicketComment> comments = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ticketId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    TicketComment comment = new TicketComment();

                    comment.setCommentId(rs.getInt("COMMENT_ID"));
                    comment.setTicketId(rs.getInt("TICKET_ID"));

                    int employeeId = rs.getInt("EMPLOYEE_ID");
                    comment.setEmployeeId(
                            rs.wasNull() ? null : employeeId
                    );

                    int adminId = rs.getInt("ADMIN_ID");
                    comment.setAdminId(
                            rs.wasNull() ? null : adminId
                    );

                    comment.setCommentText(
                            rs.getString("COMMENT_TEXT")
                    );

                    comment.setCreatedAt(
                            rs.getTimestamp("CREATED_AT")
                    );

                    comments.add(comment);
                }
            }
        }

        return comments;
    }

    public void addEmployeeComment(
            int ticketId,
            int employeeId,
            String commentText
    ) throws SQLException {

        String sql = "INSERT INTO TICKET_COMMENTS " +
                "(TICKET_ID, EMPLOYEE_ID, COMMENT_TEXT) " +
                "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ticketId);
            ps.setInt(2, employeeId);
            ps.setString(3, commentText);

            ps.executeUpdate();
        }
    }
}
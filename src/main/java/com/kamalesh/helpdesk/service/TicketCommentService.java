package com.kamalesh.helpdesk.service;

import com.kamalesh.helpdesk.dao.TicketCommentDAO;
import com.kamalesh.helpdesk.model.TicketComment;

import java.sql.SQLException;
import java.util.List;

public class TicketCommentService {

    private final TicketCommentDAO commentDAO =
            new TicketCommentDAO();

    public List<TicketComment> getCommentsByTicketId(int ticketId)
            throws SQLException {

        if (ticketId <= 0) {
            throw new IllegalArgumentException("Invalid ticket ID.");
        }

        return commentDAO.getCommentsByTicketId(ticketId);
    }

    public void addEmployeeComment(
            int ticketId,
            int employeeId,
            String commentText
    ) throws SQLException {

        if (ticketId <= 0 || employeeId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid ticket or employee ID."
            );
        }

        if (commentText == null ||
                commentText.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Comment cannot be empty."
            );
        }

        String cleanedComment = commentText.trim();

        if (cleanedComment.length() > 2000) {
            throw new IllegalArgumentException(
                    "Comment cannot exceed 2000 characters."
            );
        }

        commentDAO.addEmployeeComment(
                ticketId,
                employeeId,
                cleanedComment
        );
    }
}
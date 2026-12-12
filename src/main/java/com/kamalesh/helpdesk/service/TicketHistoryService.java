package com.kamalesh.helpdesk.service;

import com.kamalesh.helpdesk.dao.TicketHistoryDAO;
import com.kamalesh.helpdesk.model.TicketHistory;

import java.sql.SQLException;
import java.util.List;

public class TicketHistoryService {

    private final TicketHistoryDAO historyDAO =
            new TicketHistoryDAO();

    public List<TicketHistory> getHistoryByTicketId(int ticketId)
            throws SQLException {

        if (ticketId <= 0) {
            throw new IllegalArgumentException("Invalid ticket ID.");
        }

        return historyDAO.getHistoryByTicketId(ticketId);
    }
}

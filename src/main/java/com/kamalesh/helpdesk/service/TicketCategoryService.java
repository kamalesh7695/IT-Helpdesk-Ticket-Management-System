package com.kamalesh.helpdesk.service;

import com.kamalesh.helpdesk.dao.TicketCategoryDAO;
import com.kamalesh.helpdesk.model.TicketCategory;

import java.sql.SQLException;
import java.util.List;

public class TicketCategoryService {

    private final TicketCategoryDAO categoryDAO =
            new TicketCategoryDAO();

    public List<TicketCategory> getAllCategories()
            throws SQLException {

        return categoryDAO.getAllCategories();
    }
}

package com.kamalesh.helpdesk.dao;

import com.kamalesh.helpdesk.config.DBConnection;
import com.kamalesh.helpdesk.model.TicketCategory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TicketCategoryDAO {

    public List<TicketCategory> getAllCategories()
            throws SQLException {

        String sql = "SELECT * FROM TICKET_CATEGORIES " +
                "WHERE CATEGORY_STATUS = 'ACTIVE' " +
                "ORDER BY CATEGORY_ID";

        List<TicketCategory> categories = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                TicketCategory category = new TicketCategory();

                category.setCategoryId(rs.getInt("CATEGORY_ID"));
                category.setCategoryName(rs.getString("CATEGORY_NAME"));
                category.setDescription(rs.getString("DESCRIPTION"));
                category.setCreatedAt(rs.getTimestamp("CREATED_AT"));
                category.setCategoryStatus(rs.getString("CATEGORY_STATUS"));

                categories.add(category);
            }
        }

        return categories;
    }
}
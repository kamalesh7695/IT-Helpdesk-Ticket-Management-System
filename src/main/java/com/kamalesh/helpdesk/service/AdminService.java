package com.kamalesh.helpdesk.service;

import com.kamalesh.helpdesk.dao.AdminDAO;
import com.kamalesh.helpdesk.model.Admin;

import java.sql.SQLException;

public class AdminService {

    private final AdminDAO adminDAO = new AdminDAO();

    public Admin getAdminByEmail(String email)
            throws SQLException {

        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email is required.");
        }

        return adminDAO.getAdminByEmail(email);
    }
}
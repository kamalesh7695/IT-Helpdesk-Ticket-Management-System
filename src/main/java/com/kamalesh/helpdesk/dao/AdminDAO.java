package com.kamalesh.helpdesk.dao;

import com.kamalesh.helpdesk.config.DBConnection;
import com.kamalesh.helpdesk.model.Admin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminDAO {

    public Admin getAdminByEmail(String email)
            throws SQLException {

        String sql = "SELECT * FROM ADMINS WHERE EMAIL = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Admin admin = new Admin();

                    admin.setAdminId(rs.getInt("ADMIN_ID"));
                    admin.setFullName(rs.getString("FULL_NAME"));
                    admin.setEmail(rs.getString("EMAIL"));
                    admin.setPasswordHash(rs.getString("PASSWORD_HASH"));
                    admin.setRole(rs.getString("ROLE"));
                    admin.setCreatedAt(rs.getTimestamp("CREATED_AT"));
                    admin.setAccountStatus(rs.getString("ACCOUNT_STATUS"));

                    return admin;
                }
            }
        }

        return null;
    }
}
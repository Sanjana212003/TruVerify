package com.truverify.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.truverify.util.DBConnection;

public class LoginDAO {

    public String getPassword(String username) {

        String password = null;

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT password FROM users WHERE username=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                password = rs.getString("password");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return password;
    }
    
    public String getKycStatusFromUsers(String username) {

        String status = "PENDING";

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT kyc_status FROM users WHERE username=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            
            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                status = rs.getString("kyc_status");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}
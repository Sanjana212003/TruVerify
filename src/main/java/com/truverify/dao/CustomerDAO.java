package com.truverify.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.truverify.util.DBConnection;

public class CustomerDAO {

    public String[] getCustomerDetails(String customerId, String input) {

        String[] data = null;

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT name, email, mobile FROM customer_master WHERE customer_id=? AND (email=? OR mobile=?)";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, customerId);
            ps.setString(2, input);
            ps.setString(3, input);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                data = new String[3];
                data[0] = rs.getString("name");
                data[1] = rs.getString("email");
                data[2] = rs.getString("mobile");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }
}
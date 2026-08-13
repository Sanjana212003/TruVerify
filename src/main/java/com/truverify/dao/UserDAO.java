package com.truverify.dao;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import com.truverify.util.DBConnection;

public class UserDAO {

	public boolean saveUser(String customerId, String name, String email, String mobile, String username, String password, String dob) {

        boolean status = false;

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO users(customer_id, name, email, mobile, username, password, dob, kyc_status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, customerId);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, mobile);
            ps.setString(5, username);
            ps.setString(6, password);
            ps.setString(7, dob); // NEW
            ps.setString(8, "PENDING");

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
                System.out.println("User inserted successfully");
            }

        } catch (Exception e) {
            System.out.println("DB ERROR:");
            e.printStackTrace();
        }

        return status;
    }
    
    public String getEmailByUsername(String username) {

        String email = null;

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT email FROM users WHERE username=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                email = rs.getString("email");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return email;
    }
    
    public String getNameByUsername(String username) {

        String name = null;

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT name FROM users WHERE username=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                name = rs.getString("name");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return name;
    }
    
    public String getDobByUsername(String username) {

        String dob = null;

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT dob FROM users WHERE username=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                dob = rs.getString("dob"); // format: yyyy-MM-dd
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return dob;
    } 
    
    public List<String[]> getVerifiedUsers() {

        List<String[]> list = new ArrayList<>();

        try {

            Connection conn = DBConnection.getConnection();

            String sql =
                    "SELECT u.username, u.email, k.aadhaar, k.pan, u.dob " +
                    "FROM users u " +
                    "JOIN kyc_details k ON u.username = k.username " +
                    "WHERE u.kyc_status='VERIFIED'";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                String[] arr = new String[5];

                arr[0] = rs.getString("username");
                arr[1] = rs.getString("email");
                arr[2] = rs.getString("aadhaar");
                arr[3] = rs.getString("pan");
                arr[4] = rs.getString("dob");

                list.add(arr);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public String getMobileByUsername(String username) {

        String mobile = null;

        try {

            Connection conn = DBConnection.getConnection();

            String sql =
                "SELECT mobile FROM users WHERE username=?";

            PreparedStatement ps =
                conn.prepareStatement(sql);

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                mobile = rs.getString("mobile");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return mobile;
    }
}
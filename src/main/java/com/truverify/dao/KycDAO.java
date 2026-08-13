package com.truverify.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.truverify.util.DBConnection;

public class KycDAO {

    public boolean saveKYC(String username, String aadhaar, String pan,
                           String idImage, String faceData, String status) {

        boolean result = false;

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO kyc_details(username,aadhaar,pan,id_image,face_data,kyc_status) VALUES (?,?,?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, aadhaar);
            ps.setString(3, pan);
            ps.setString(4, idImage);
            ps.setString(5, faceData);
            ps.setString(6, status);

            int rows = ps.executeUpdate();

            if (rows > 0) result = true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }
    
    public String getKycStatus(String username) {

        String status = "NOT_DONE";

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT kyc_status FROM kyc_details WHERE username=? ORDER BY id DESC LIMIT 1";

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
    
    public boolean updateUserKycStatusByCustomerId(String customerId, String status) {

        boolean result = false;

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "UPDATE users SET kyc_status=? WHERE customer_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, status);
            ps.setString(2, customerId);

            int rows = ps.executeUpdate();

            System.out.println("Rows updated in USERS (customer_id): " + rows);

            if (rows > 0) {
                result = true;
                System.out.println("USERS TABLE UPDATED SUCCESSFULLY");
            } else {
                System.out.println("NO ROW UPDATED - CHECK customer_id");
            }

        } catch (Exception e) {
            System.out.println("ERROR UPDATING USERS TABLE");
            e.printStackTrace();
        }

        return result;
    }
    
    public boolean isKycAlreadyDone(String username) {

        boolean done = false;

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT kyc_status FROM kyc_details WHERE username=? ORDER BY id DESC LIMIT 1";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String status = rs.getString("kyc_status");

                if ("VERIFIED".equalsIgnoreCase(status)) {
                    done = true;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return done;
    }
}
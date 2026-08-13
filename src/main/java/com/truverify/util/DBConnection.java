package com.truverify.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
            ConfigUtil.getProperty("db.url");

    private static final String USER =
            ConfigUtil.getProperty("db.username");

    private static final String PASSWORD =
            ConfigUtil.getProperty("db.password");

    public static Connection getConnection() {

        Connection conn = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

            System.out.println("DB Connected");

        } catch (Exception e) {

            System.out.println("DB Connection Failed");

            e.printStackTrace();
        }

        return conn;
    }
}
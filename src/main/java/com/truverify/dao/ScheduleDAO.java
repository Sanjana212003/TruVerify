package com.truverify.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.truverify.notification.NotificationRequest;
import com.truverify.util.DBConnection;

public class ScheduleDAO {

    public void saveSchedule(
            String username,
            String channel,
            String frequency,
            LocalDateTime nextRun
    ) {

        try {

            Connection conn = DBConnection.getConnection();

            String sql =
                    "INSERT INTO notification_schedule " +
                    "(username, channel, frequency, next_run) " +
                    "VALUES (?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, channel);
            ps.setString(3, frequency);
            ps.setTimestamp(
                    4,
                    Timestamp.valueOf(nextRun)
            );

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<NotificationRequest> getDueSchedules() {

        List<NotificationRequest> list =
                new ArrayList<>();

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * " +
                    "FROM notification_schedule " +
                    "WHERE active='Y' " +
                    "AND next_run <= NOW()";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                NotificationRequest req =
                        new NotificationRequest();

                req.setUsername(
                        rs.getString("username")
                );

                req.setChannel(
                        rs.getString("channel")
                );

                req.setFrequency(
                        rs.getString("frequency")
                );

                req.setNextRun(
                        rs.getTimestamp("next_run")
                                .toLocalDateTime()
                );

                list.add(req);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void updateNextRun(
            String username,
            String channel,
            LocalDateTime nextRun
    ) {

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "UPDATE notification_schedule " +
                    "SET next_run=? " +
                    "WHERE username=? " +
                    "AND channel=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setTimestamp(
                    1,
                    Timestamp.valueOf(nextRun)
            );

            ps.setString(2, username);
            ps.setString(3, channel);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
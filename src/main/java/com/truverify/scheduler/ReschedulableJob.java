package com.truverify.scheduler;

import org.quartz.*;

import com.truverify.notification.NotificationRequest;
import com.truverify.queue.NotificationQueue;
import com.truverify.dao.UserDAO;

import java.time.LocalDateTime;

public class ReschedulableJob implements Job {

    @Override
    public void execute(JobExecutionContext context) {

        try {

            JobDataMap data = context.getJobDetail().getJobDataMap();

            String username = data.getString("username");
            String message = data.getString("message");
            String channel = data.getString("channel");
            String frequency = data.getString("frequency");

            // 🔹 Fetch email
            UserDAO dao = new UserDAO();
            String email = dao.getEmailByUsername(username);

            if (email == null) {
                System.out.println("Email not found for " + username);
                return;
            }

            // 🔹 Push to queue
            NotificationRequest req = new NotificationRequest();
            req.setTo(email);
            req.setMessage(message);
            req.setChannel(channel);
            req.setSubject("Scheduled Notification");

            NotificationQueue.add(req);

            System.out.println("Notification sent for: " + username);

            // 🔴 RESCHEDULE NEXT RUN
            LocalDateTime next = calculateNextRun(LocalDateTime.now(), frequency);

            Trigger newTrigger = TriggerBuilder.newTrigger()
                    .startAt(java.sql.Timestamp.valueOf(next))
                    .build();

            context.getScheduler().scheduleJob(
                    context.getJobDetail(),
                    newTrigger
            );

            System.out.println("Next run scheduled at: " + next);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private LocalDateTime calculateNextRun(LocalDateTime now, String frequency) {

        switch (frequency) {
            case "DAILY": return now.plusDays(1);
            case "WEEKLY": return now.plusWeeks(1);
            case "FORTNIGHTLY": return now.plusDays(14);
            case "MONTHLY": return now.plusMonths(1);
            case "YEARLY": return now.plusYears(1);
            default: return now.plusDays(1);
        }
    }
}
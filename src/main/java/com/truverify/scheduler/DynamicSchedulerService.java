package com.truverify.scheduler;

import org.quartz.*;
import org.quartz.impl.StdSchedulerFactory;

import com.truverify.notification.NotificationRequest;

import java.time.LocalDateTime;

public class DynamicSchedulerService {

    private static Scheduler scheduler;

    static {

        try {

            scheduler = StdSchedulerFactory.getDefaultScheduler();
            scheduler.start();

            System.out.println("Quartz Scheduler Started");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔴 MAIN METHOD
    public static void scheduleJobWithReschedule(
            String username,
            LocalDateTime dateTime,
            String frequency,
            NotificationRequest req
    ) {

        try {

            int jobId = (int) (System.currentTimeMillis() % 100000);

            JobDetail job = JobBuilder.newJob(ReschedulableJob.class)
                    .withIdentity("job_" + jobId)
                    .usingJobData("username", username)
                    .usingJobData("message", req.getMessage())
                    .usingJobData("channel", req.getChannel())
                    .usingJobData("subject", req.getSubject())
                    .usingJobData("frequency", frequency)
                    .build();

            Trigger trigger = TriggerBuilder.newTrigger()
                    .withIdentity("trigger_" + jobId)
                    .startAt(java.sql.Timestamp.valueOf(dateTime))
                    .build();

            scheduler.scheduleJob(job, trigger);

            System.out.println("Job scheduled successfully for: " + dateTime);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
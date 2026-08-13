package com.truverify.scheduler;

import org.quartz.*;
import org.quartz.impl.StdSchedulerFactory;

public class EventSchedulerInitializer {

    public static void initializeEvents() {

        try {

            Scheduler scheduler =
                    StdSchedulerFactory.getDefaultScheduler();

            scheduler.start();

            // 🔴 MONTHLY BANK STATEMENT JOB

            JobDetail monthlyJob =
                    JobBuilder.newJob(MonthlyStatementJob.class)
                    .withIdentity("monthlyStatementJob")
                    .build();

            // Runs every 1 minute

            Trigger monthlyTrigger =
                    TriggerBuilder.newTrigger()
                    .withSchedule(
                            CronScheduleBuilder.cronSchedule(
                                    "0 0 10 1 * ?" 
                            )
                    )
                    .build();

            scheduler.scheduleJob(
                    monthlyJob,
                    monthlyTrigger
            );

            System.out.println(
                    "Monthly Statement Scheduler Initialized"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
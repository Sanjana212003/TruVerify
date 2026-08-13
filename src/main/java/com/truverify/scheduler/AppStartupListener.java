package com.truverify.scheduler;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

public class AppStartupListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {

        System.out.println("Application Started");

        // 🔴 Initialize event schedules
        EventSchedulerInitializer.initializeEvents();
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {

        System.out.println("Application Stopped");
    }
}
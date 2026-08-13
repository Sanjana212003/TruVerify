package com.truverify.scheduler;

import org.quartz.Job;
import org.quartz.JobExecutionContext;

import com.truverify.dao.ScheduleDAO;
import com.truverify.dao.UserDAO;
import com.truverify.notification.NotificationRequest;
import com.truverify.queue.NotificationQueue;
import com.truverify.util.NotificationTemplateUtil;
import com.truverify.util.PdfGenerator;

import java.io.File;
import java.time.LocalDateTime;
import java.util.List;

public class MonthlyStatementJob implements Job {

	@Override
	public void execute(JobExecutionContext context) {

	    try {

	        ScheduleDAO scheduleDAO = new ScheduleDAO();

	        UserDAO userDAO = new UserDAO();

	        List<NotificationRequest> dueSchedules = scheduleDAO.getDueSchedules();

	        for (NotificationRequest schedule: dueSchedules) {
	            String username = schedule.getUsername();
	            String channel = schedule.getChannel();
	            String frequency = schedule.getFrequency();
	            String email = userDAO.getEmailByUsername(username);
	            String mobile = userDAO.getMobileByUsername(username);

	            String destination = "EMAIL".equals(channel)? email: mobile;

	            NotificationRequest req = new NotificationRequest();

	            req.setChannel(channel);
	            req.setTo(destination);
	            req.setSubject("Monthly Statement");
	            req.setMessage(
	                    NotificationTemplateUtil
	                            .getMonthlyStatementMessage(username)
	            );

	            NotificationQueue.add(req);

	            LocalDateTime nextRun = calculateNextRun(schedule.getNextRun(),frequency);

	            scheduleDAO.updateNextRun(
	                    username,
	                    channel,
	                    nextRun
	            );

	            System.out.println("Statement sent to "+ username);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	private LocalDateTime calculateNextRun(
	        LocalDateTime current,
	        String frequency
	) {

	    switch (frequency) {
	        case "DAILY":
	            return current.plusDays(1);

	        case "WEEKLY":
	            return current.plusWeeks(1);

	        case "FORTNIGHTLY":
	            return current.plusDays(14);

	        case "MONTHLY":
	            return current.plusMonths(1);

	        case "YEARLY":
	            return current.plusYears(1);

	        default:
	            return current.plusMonths(1);
	    }
	}
}
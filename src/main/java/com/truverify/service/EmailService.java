package com.truverify.service;

import com.truverify.notification.*;
import com.truverify.util.ConfigUtil;

import jakarta.mail.*;
import jakarta.mail.internet.*;

import java.io.File;
import java.util.List;
import java.util.Properties;

public class EmailService implements INotificationService {

	private static final String FROM_EMAIL =
	        ConfigUtil.getProperty("mail.from");

	private static final String PASSWORD =
	        ConfigUtil.getProperty("mail.password");

    @Override
    public void send(NotificationRequest request) throws Exception {

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(FROM_EMAIL, PASSWORD);
            }
        });

        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(FROM_EMAIL));
        message.setRecipients(
                Message.RecipientType.TO,
                InternetAddress.parse(request.getTo())
        );

        message.setSubject(request.getSubject());

        Multipart multipart = new MimeMultipart();

        // TEXT BODY
        MimeBodyPart textPart = new MimeBodyPart();
        textPart.setText(request.getMessage());
        multipart.addBodyPart(textPart);

        // 📎 ATTACHMENT (PASSWORD PROTECTED PDF)
        List<File> files = request.getAttachments();

        if (files != null) {
            for (File file : files) {

                MimeBodyPart attachPart = new MimeBodyPart();
                attachPart.attachFile(file);

                multipart.addBodyPart(attachPart);
            }
        }

        message.setContent(multipart);

        System.out.println("SENDING EMAIL TO: " + request.getTo());

        Transport.send(message);

        System.out.println("EMAIL SENT SUCCESSFULLY");
    }
}
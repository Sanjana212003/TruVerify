package com.truverify.notification;

import com.truverify.service.*;

import java.util.HashMap;
import java.util.Map;

public class NotificationDispatcher {

    private static Map<String, INotificationService> services = new HashMap<>();

    static {
        services.put("EMAIL", new EmailService());
        services.put("SMS", new SmsService());
        services.put("WHATSAPP", new WhatsAppService());
    }

    public static void dispatch(NotificationRequest request) {

        INotificationService service = services.get(request.getChannel());

        if (service == null) {
            throw new RuntimeException("No service found");
        }

        try {
            service.send(request);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
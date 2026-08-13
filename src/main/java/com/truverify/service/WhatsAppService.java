package com.truverify.service;

import com.truverify.notification.INotificationService;
import com.truverify.notification.NotificationRequest;
import com.truverify.util.ConfigUtil;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;

public class WhatsAppService implements INotificationService {

    private static final String ACCOUNT_SID =
            ConfigUtil.getProperty("twilio.sid");

    private static final String AUTH_TOKEN =
            ConfigUtil.getProperty("twilio.token");

    @Override
    public void send(NotificationRequest request) {

        try {

            Twilio.init(
                    ACCOUNT_SID,
                    AUTH_TOKEN
            );

            Message.creator(
                    new com.twilio.type.PhoneNumber(
                            "whatsapp:+91" + request.getTo()
                    ),
                    new com.twilio.type.PhoneNumber(
                            "whatsapp:+14155238886"
                    ),
                    request.getMessage()
            ).create();

        } catch (Exception e) {

            System.out.println(
                    "WhatsApp Delivery Failed"
            );

            e.printStackTrace();
        }
    }
}
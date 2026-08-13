package com.truverify.service;

import com.truverify.notification.INotificationService;
import com.truverify.notification.NotificationRequest;
import com.truverify.util.ConfigUtil;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class SmsService implements INotificationService {

    private static final String API_KEY =
            ConfigUtil.getProperty("sms.api.key");

    @Override
    public void send(NotificationRequest request) {

        try {

            URL url =
                    new URL("https://www.fast2sms.com/dev/bulkV2");

            HttpURLConnection conn =
                    (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");

            conn.setRequestProperty(
                    "authorization",
                    API_KEY
            );

            conn.setRequestProperty(
                    "Content-Type",
                    "application/x-www-form-urlencoded"
            );

            conn.setDoOutput(true);

            String data =
                    "sender_id=FSTSMS" +
                    "&message=" + request.getMessage() +
                    "&language=english" +
                    "&route=q" +
                    "&numbers=" + request.getTo();

            OutputStream os = conn.getOutputStream();
            os.write(data.getBytes());
            os.flush();
            os.close();

            conn.getResponseCode();

        } catch (Exception e) {

            System.out.println(
                    "SMS Delivery Failed"
            );

            e.printStackTrace();
        }
    }
}
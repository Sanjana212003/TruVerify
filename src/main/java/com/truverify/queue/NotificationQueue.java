package com.truverify.queue;

import java.util.concurrent.*;

import com.truverify.notification.*;

public class NotificationQueue {

    private static final int THREAD_COUNT = 10;

    private static ExecutorService executor =
            Executors.newFixedThreadPool(THREAD_COUNT);

    private static BlockingQueue<NotificationRequest> queue =
            new LinkedBlockingQueue<>();

    static {
        startConsumer();
    }

    public static void add(NotificationRequest request) {
        System.out.println("QUEUE ADD → " + request.getTo());
        queue.offer(request);
    }

    private static void startConsumer() {

        Runnable consumer = () -> {
            while (true) {
                try {
                	NotificationRequest req = queue.take();
                	System.out.println("QUEUE TAKE → " + req.getTo());

                	executor.submit(() -> {
                	    System.out.println("THREAD START → " + req.getTo());
                	    NotificationDispatcher.dispatch(req);
                	    System.out.println("THREAD END → " + req.getTo());
                	});

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };

        new Thread(consumer).start();
    }
}
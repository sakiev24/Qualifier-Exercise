package com.example.qualifierexercise;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final MessageSender emailSender;
    private final MessageSender smsSender;

    public NotificationService(
            @Qualifier("emailSender") MessageSender emailSender,
            @Qualifier("smsSender") MessageSender smsSender
    ) {
        this.emailSender = emailSender;
        this.smsSender = smsSender;
    }

    public void notifyByEmail(String user, String message) {
        emailSender.send(user, message);
    }

    public void notifyBySms(String user, String message) {
        smsSender.send(user, message);
    }

    public void notifyByBoth(String user, String message) {
        System.out.println("=== SENDING BOTH NOTIFICATIONS ===");
        emailSender.send(user, message);
        smsSender.send(user, message);
    }
}
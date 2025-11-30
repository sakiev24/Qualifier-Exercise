package com.example.qualifierexercise;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notify")
public class NotificationController {

    private final NotificationService notificationService;

    @Autowired
    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/email")
    public String notifyByEmail(@RequestParam String user, @RequestParam String message) {
        notificationService.notifyByEmail(user, message);
        return "Email notification sent to: " + user;
    }

    @PostMapping("/sms")
    public String notifyBySms(@RequestParam String user, @RequestParam String message) {
        notificationService.notifyBySms(user, message);
        return "SMS notification sent to: " + user;
    }

    @PostMapping("/both")
    public String notifyByBoth(@RequestParam String user, @RequestParam String message) {
        notificationService.notifyByBoth(user, message);
        return "Both notifications sent to: " + user;
    }

    @GetMapping("/test")
    public String test() {
        return "Notification Service is running! Use POST requests to /notify/email or /notify/sms";
    }
}
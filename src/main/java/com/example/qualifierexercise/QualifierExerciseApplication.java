package com.example.qualifierexercise;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class QualifierExerciseApplication implements CommandLineRunner {

    private final NotificationService notificationService;

    public QualifierExerciseApplication(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public static void main(String[] args) {
        SpringApplication.run(QualifierExerciseApplication.class, args);
    }

    @Override
    public void run(String... args) {
        System.out.println("\n=== @QUALIFIER EXERCISE ===");
        System.out.println("Testing multiple implementations...");

        // Test the service on startup
        notificationService.notifyByEmail("startup@test.com", "Application started successfully!");
        notificationService.notifyBySms("+1234567890", "App is running!");

        System.out.println("\n=== AVAILABLE ENDPOINTS ===");
        System.out.println("GET  http://localhost:8080/notify/test");
        System.out.println("POST http://localhost:8080/notify/email?user=test@email.com&message=Hello");
        System.out.println("POST http://localhost:8080/notify/sms?user=+1234567890&message=Hello");
        System.out.println("POST http://localhost:8080/notify/both?user=test&message=Hello");
        System.out.println("\n=== APPLICATION READY ===\n");
    }
}
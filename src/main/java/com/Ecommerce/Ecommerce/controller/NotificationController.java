
package com.Ecommerce.Ecommerce.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.Ecommerce.Ecommerce.entity.Notification;
import com.Ecommerce.Ecommerce.service.NotificationService;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/send")
    public Notification sendNotification(
            @RequestParam Long userId,
            @RequestParam String message) {

        return notificationService.createNotification(userId, message);
    }

    @GetMapping("/user/{userId}")
    public List<Notification> getUserNotifications(
            @PathVariable Long userId) {

        return notificationService.getUserNotifications(userId);
    }

    @GetMapping("/all")
    public List<Notification> getAllNotifications() {
        return notificationService.getAllNotifications();
    }
}


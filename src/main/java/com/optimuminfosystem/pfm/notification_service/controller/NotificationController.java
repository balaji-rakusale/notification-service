package com.optimuminfosystem.pfm.notification_service.controller;

import com.optimuminfosystem.pfm.notification_service.model.Notification;
import com.optimuminfosystem.pfm.notification_service.service.NotificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    private static final Logger log = LoggerFactory.getLogger(NotificationController.class);

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    /**
     * Creates a new notification.
     *
     * @param notification Notification object containing userId, category, budgetAmount, expenseAmount, description
     * @return The saved Notification object
     */
    @PostMapping
    public Notification createNotification(@RequestBody Notification notification) {
        log.info("Creating notification: {}", notification);
        Notification saved = notificationService.createNotification(notification);
        log.info("Notification created successfully: {}", saved);
        return saved;
    }

    /**
     * Retrieves all notifications for a specific user.
     *
     * @param userId User ID
     * @return List of Notification objects
     */
    @GetMapping("/{userId}")
    public List<Notification> getNotifications(@PathVariable Long userId) {
        log.info("Fetching notifications for userId: {}", userId);
        return notificationService.getNotificationsByUserId(userId);
    }
}

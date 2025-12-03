package org.uca.springcorelab7.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.uca.springcorelab7.service.NotificationService;

@RestController
@RequestMapping("/notify")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/simple")
    public ResponseEntity<String> sendSimple(
            @RequestParam(defaultValue = "user@example.com") String to,
            @RequestParam String message) {

        notificationService.send("email", to, message);
        return ResponseEntity.ok("Email notification sent");
    }

    @PostMapping("/all")
    public ResponseEntity<String> sendToAll(
            @RequestParam(defaultValue = "user@example.com") String to,
            @RequestParam String message) {

        notificationService.sendToAll(to, message);
        return ResponseEntity.ok("Notifications sent to all active channels");
    }
}
package com.smartcampus.controller;

import com.smartcampus.entity.Notification;
import com.smartcampus.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
@CrossOrigin
public class NotificationController {
    private final NotificationRepository notifications;
    @GetMapping("/user/{userId}") public List<Notification> forUser(@PathVariable Long userId){return notifications.findByUserIdOrderByCreatedAtDesc(userId);}
    @PostMapping public Notification create(@RequestBody Notification notification){notification.setCreatedAt(LocalDateTime.now());return notifications.save(notification);}
    @PatchMapping("/{id}/read") public Notification read(@PathVariable Long id){Notification n=notifications.findById(id).orElseThrow();n.setRead(true);return notifications.save(n);}
    @PatchMapping("/user/{userId}/read-all") public void readAll(@PathVariable Long userId){notifications.findByUserIdOrderByCreatedAtDesc(userId).forEach(n->{n.setRead(true);notifications.save(n);});}
}

package com.Notification_Service.controller;

import com.Notification_Service.dto.NotificationRequest;
import com.Notification_Service.dto.NotificationResponse;
import com.Notification_Service.service.NotificationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<NotificationResponse> create(@Valid @RequestBody NotificationRequest request)
    {
        NotificationResponse created=service.createNotification(request);
        return ResponseEntity.created(URI.create("/api/v1/notifications/" + created.getId())).body(created);
    }
    @GetMapping("/{id}")
    public ResponseEntity<NotificationResponse> getById(@PathVariable Long id){
        NotificationResponse resp = service.getNotification(id);
        return ResponseEntity.ok(resp);
    }

    @GetMapping
    public ResponseEntity<List<NotificationResponse>> getAll(@RequestParam(value = "recipient", required = false) String recipient) {
        if (recipient != null) {
            return ResponseEntity.ok(service.getByRecipient(recipient));
        }
        return ResponseEntity.ok(service.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<NotificationResponse> update(@PathVariable Long id, @Valid @RequestBody NotificationRequest request) {
        NotificationResponse updated = service.updateNotification(id, request);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteNotification(id);
        return ResponseEntity.noContent().build();
    }
}

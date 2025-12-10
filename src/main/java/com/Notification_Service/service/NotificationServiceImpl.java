package com.Notification_Service.service;

import com.Notification_Service.Entity.Notification;
import com.Notification_Service.Exception.ResourceNotFound;
import com.Notification_Service.dto.NotificationRequest;
import com.Notification_Service.dto.NotificationResponse;
import com.Notification_Service.repository.NotificationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificationServiceImpl implements NotificationService {

    private static final Logger log = LoggerFactory.getLogger(NotificationServiceImpl.class);
    private final NotificationRepository repository;

    public NotificationServiceImpl(NotificationRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    @CacheEvict(value = "notifications", allEntries = true)
    public NotificationResponse createNotification(NotificationRequest request) {

        log.info("Creating notification for recipient={}", request.getRecipient());

        Notification n = new Notification();
        n.setRecipient(request.getRecipient());
        n.setMessage(request.getMessage());
        n.setType(request.getType());
        n.setSent(false);

        Notification saved = repository.save(n);

        return toResponse(saved);
    }

    private NotificationResponse toResponse(Notification n) {

        NotificationResponse response = new NotificationResponse();
        response.setId(n.getId());
        response.setRecipient(n.getRecipient());
        response.setMessage(n.getMessage());
        response.setType(n.getType());
        response.setSent(n.isSent());
        response.setCreatedAt(n.getCreatedAt());

        return response;
    }

    @Override
    public NotificationResponse getNotification(Long id) {
        log.info("Fetching notification id={}", id);

        Notification n = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Notification not found with id=" + id));

        return toResponse(n);
    }

    @Override
    public List<NotificationResponse> getByRecipient(String recipient) {
        log.info("Fetching notifications for recipient={}", recipient);

        return repository.findByRecipient(recipient)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<NotificationResponse> getAll() {
        log.info("Fetching all notifications");

        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public NotificationResponse updateNotification(Long id, NotificationRequest request) {

        Notification n = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Notification not found with id=" + id));

        n.setRecipient(request.getRecipient());
        n.setMessage(request.getMessage());
        n.setType(request.getType());

        Notification updated = repository.save(n);

        return toResponse(updated);
    }

    @Override
    @Transactional
    public void deleteNotification(Long id) {

        if (!repository.existsById(id)) {
            throw new ResourceNotFound("Notification not found with id=" + id);
        }

        repository.deleteById(id);
        log.info("Deleted notification id={}", id);
    }
}

package com.Notification_Service.dto;

import lombok.Builder;

import java.time.Instant;

@Builder
public class NotificationResponse {


    private Long id;
    private String recipient;
    private String message;
    private String type;
    private boolean sent;
    private Instant createdAt;


    public NotificationResponse() {
    }

    public NotificationResponse(Long id, String recipient, String message, String type, boolean sent, Instant createdAt) {
        this.id = id;
        this.recipient = recipient;
        this.message = message;
        this.type = type;
        this.sent = sent;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isSent() {
        return sent;
    }

    public void setSent(boolean sent) {
        this.sent = sent;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}

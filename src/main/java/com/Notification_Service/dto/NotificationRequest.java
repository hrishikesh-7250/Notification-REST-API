package com.Notification_Service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public class NotificationRequest {

    @NotBlank(message = "recipient must not be blank")
    private String recipient;


    @NotBlank(message = "message must not be blank")
    @Size(max = 1000, message = "message must be at most 1000 chars")
    private String message;


    @NotNull(message = "type is required")
    private String type; // Could use enum in future


    public NotificationRequest() {
    }

    public NotificationRequest(String recipient, String message, String type) {
        this.recipient = recipient;
        this.message = message;
        this.type = type;
    }

    public @NotBlank(message = "recipient must not be blank") String getRecipient() {
        return recipient;
    }

    public void setRecipient(@NotBlank(message = "recipient must not be blank") String recipient) {
        this.recipient = recipient;
    }

    public @NotBlank(message = "message must not be blank") @Size(max = 1000, message = "message must be at most 1000 chars") String getMessage() {
        return message;
    }

    public void setMessage(@NotBlank(message = "message must not be blank") @Size(max = 1000, message = "message must be at most 1000 chars") String message) {
        this.message = message;
    }

    public @NotNull(message = "type is required") String getType() {
        return type;
    }

    public void setType(@NotNull(message = "type is required") String type) {
        this.type = type;
    }
}

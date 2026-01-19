package com.example.ecommerce.dto;

import java.util.Map;

public class PaymentWebhookRequest {
    private String event;
    private Map<String, Object> payload;

    // Getters and Setters
    public String getEvent() { return event; }
    public void setEvent(String event) { this.event = event; }

    public Map<String, Object> getPayload() { return payload; }
    public void setPayload(Map<String, Object> payload) { this.payload = payload; }

    // Helper method to access the inner payment object easier
    public Map<String, Object> getPaymentEntity() {
        if (payload != null && payload.containsKey("payment")) {
            return (Map<String, Object>) payload.get("payment");
        }
        return null;
    }
}
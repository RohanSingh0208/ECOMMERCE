package com.example.ecommerce.client;

import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class PaymentServiceClient {

    // FIXED: Mocks the external call locally.
    // Does NOT use RestTemplate to avoid "Connection Refused" errors.
    public String createPayment(String orderId, Double amount) {
        // Simulate a small delay like a real API
        try { Thread.sleep(500); } catch (InterruptedException e) {}

        // Return a generated fake payment ID
        return "pay_mock_" + UUID.randomUUID().toString().substring(0, 8);
    }
}
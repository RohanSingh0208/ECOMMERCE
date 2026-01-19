package com.example.ecommerce.webhook;

import com.example.ecommerce.dto.PaymentWebhookRequest;
import com.example.ecommerce.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/webhooks")
public class PaymentWebhookController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/payment")
    public ResponseEntity<String> handlePaymentWebhook(@RequestBody PaymentWebhookRequest request) {
        // 1. Log the incoming webhook (for debugging)
        System.out.println("Received Webhook Event: " + request.getEvent());

        // 2. Extract the 'payment' object from the payload
        // The DTO helper method we created earlier makes this easy
        Map<String, Object> paymentEntity = request.getPaymentEntity();

        if (paymentEntity != null) {
            // 3. Delegate processing to the Service Layer
            paymentService.processWebhook(request.getEvent(), paymentEntity);
            return ResponseEntity.ok("Webhook processed");
        } else {
            return ResponseEntity.badRequest().body("Invalid Payload");
        }
    }
}
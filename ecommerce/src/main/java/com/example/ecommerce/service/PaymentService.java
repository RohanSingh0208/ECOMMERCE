package com.example.ecommerce.service;

import com.example.ecommerce.client.PaymentServiceClient;
import com.example.ecommerce.model.Order;
import com.example.ecommerce.model.Payment;
import com.example.ecommerce.repository.OrderRepository;
import com.example.ecommerce.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class PaymentService {

    @Autowired private PaymentRepository paymentRepository;
    @Autowired private OrderRepository orderRepository;
    @Autowired private PaymentServiceClient paymentServiceClient;

    public Payment createPayment(String orderId, Double amount) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // Call the Client (now mocked to succeed)
        String externalPaymentId = paymentServiceClient.createPayment(orderId, amount);

        if (externalPaymentId == null) {
            throw new RuntimeException("Payment Gateway failed");
        }

        // Create Payment Record as PENDING
        Payment payment = new Payment(orderId, amount, "PENDING", externalPaymentId);
        return paymentRepository.save(payment);
    }

    public void processWebhook(String event, Map<String, Object> paymentPayload) {
        // Only handle captured events
        if (!"payment.captured".equals(event)) {
            System.out.println("Ignoring event: " + event);
            return;
        }

        String paymentId = (String) paymentPayload.get("id");
        String status = (String) paymentPayload.get("status");

        System.out.println("Processing Webhook for Payment ID: " + paymentId);

        // Find payment by external ID
        Payment payment = paymentRepository.findByPaymentId(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        if ("captured".equalsIgnoreCase(status)) {
            payment.setStatus("SUCCESS");
            paymentRepository.save(payment);

            // Update Order Status
            Order order = orderRepository.findById(payment.getOrderId()).orElseThrow();
            order.setStatus("PAID");
            orderRepository.save(order);
            System.out.println("Order " + order.getId() + " updated to PAID");
        } else {
            payment.setStatus("FAILED");
            paymentRepository.save(payment);
        }
    }
}
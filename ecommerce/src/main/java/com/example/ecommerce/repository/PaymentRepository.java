package com.example.ecommerce.repository;

import com.example.ecommerce.model.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentRepository extends MongoRepository<Payment, String> {

    // Find payment by Order ID (to check status)
    Optional<Payment> findByOrderId(String orderId);

    // Find payment by External Payment ID (used by Webhook to identify the transaction)
    Optional<Payment> findByPaymentId(String paymentId);
}
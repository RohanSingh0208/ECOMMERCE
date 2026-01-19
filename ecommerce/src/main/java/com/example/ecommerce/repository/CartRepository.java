package com.example.ecommerce.repository;

import com.example.ecommerce.model.CartItem;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepository extends MongoRepository<CartItem, String> {

    // Find all items in a specific user's cart
    List<CartItem> findByUserId(String userId);

    // Check if a specific product is already in the user's cart (to update quantity)
    Optional<CartItem> findByUserIdAndProductId(String userId, String productId);

    // Clear the cart after an order is placed
    void deleteByUserId(String userId);
}
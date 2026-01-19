# 🛒 Minimal E-Commerce Backend API

A robust Spring Boot application that demonstrates the complete lifecycle of an online purchase: **Product Selection → Shopping Cart → Order Placement → Payment Processing → Webhook Status Updates**.

This project implements a **Mock Payment Gateway** to simulate real-world asynchronous payment flows without requiring external credentials.

---

## 🚀 Features

* **Product Management**: Create and list products with stock management.
* **Shopping Cart**: Add items, view current cart, and clear cart after checkout.
* **Order System**: Convert cart items into persistent orders with status tracking.
* **Payment Integration**:
    * Initiates payments via a service client.
    * **Mock Implementation**: Simulates a payment gateway (like Razorpay/Stripe) locally.
* **Webhook Handling**: Listens for asynchronous "payment captured" events to automatically update order status from `CREATED` to `PAID`.
* **Data Persistence**: Uses **MongoDB** to store all records.

---

## 🛠️ Tech Stack

* **Language**: Java 17
* **Framework**: Spring Boot 3.x
* **Database**: MongoDB
* **Build Tool**: Maven

---

## 📂 Project Structure
```
com.example.ecommerce
├── client      # Clients for external services (PaymentMock)
├── config      # Configuration files (RestTemplate)
├── controller  # REST API Endpoints
├── dto         # Data Transfer Objects (Request/Response)
├── model       # MongoDB Entities (User, Order, Product)
├── repository  # Database Interfaces
├── service     # Business Logic
└── webhook     # Listeners for external callbacks
```
---

## ⚙️ Setup & Installation

### 1. Prerequisites
* Java Development Kit (JDK) 17 or higher
* MongoDB installed and running locally on port `27017` (or use a cloud URI)
* Maven

### 2. Clone the Repository
```bash
git clone [https://github.com/RohanSingh0208/ECOMMERCE.git](https://github.com/RohanSingh0208/ECOMMERCE.git)
cd ECOMMERCE

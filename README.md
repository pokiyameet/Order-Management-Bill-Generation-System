# 🛒 Billing & Stock Management System (Spring Boot)

A full-featured **Billing & Inventory Management System** built using **Spring Boot**.  
This system manages customers, products, billing, stock updates, and admin alerts, along with GST calculation and payment confirmation.

---

## 🚀 Features / Modules

### 👤 Customer Module
- Input customer details (Name, Mobile Number).
- Browse products & purchase with product count.
- Receive bill with GST calculation.
- Get notifications (SMS/Email) after purchase.

### 📦 Product & Stock Module
- Add, update, and delete products.
- Auto-update stock when purchases happen.
- Generate stock reports.
- Check stock thresholds and send alerts to Admin when low.

### 🧾 Billing & Reports
- Bill generation with:
  - Product details
  - Quantity
  - Price
  - GST applied
  - Final amount
- Generate daily/weekly/monthly sales reports.
- Export reports to CSV/Excel/PDF.

### 🛂 Administrator Module
- Manage products & stock.
- View sales reports & stock alerts.
- Confirm payments.
- Manage GST configuration.
- Receive automated stock threshold alerts.

### 💳 Payment Module
- Payment gateway API integration.
- Confirm payment status before bill finalization.
- Handle success & failure cases.

### 🔔 Notification Module
- Send SMS/email notification to customer on successful purchase.
- Alert Admin for low stock or failed payments.

---

## 🛠️ Tech Stack

- **Java 17+**  
- **Spring Boot 3+**  
- **Spring Data JPA**  
- **MySQL / PostgreSQL**  
- **Spring Security + JWT (optional)**  
- **Payment API Integration (Razorpay/Stripe/PayPal)**  
- **Notification Service (Twilio/Email API)**  

---

# 🔔 Notification API – Spring Boot Service

![Java](https://img.shields.io/badge/Java-17%2B-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-green)
![Twilio](https://img.shields.io/badge/Twilio-WhatsApp%20API-red)
![Email](https://img.shields.io/badge/Email-Gmail%20SMTP-yellow)
![License](https://img.shields.io/badge/License-MIT-lightgrey)

---

## 📖 Overview

The **Notification API** is a standalone microservice built using **Spring Boot** that automatically sends **delivery notifications** to customers via **Email** and **WhatsApp (Twilio API)**.

This API supports:
- Automatic daily notifications (7 AM schedule)
- Manual notification triggering through REST endpoint
- OTP generation for secure delivery confirmation
- Integration with order and customer data

---

## 🚀 Features

- 🔁 Scheduled job to send delivery notifications daily at **7 AM**
- 💬 WhatsApp messaging via **Twilio API**
- 📧 Email notifications using **Gmail SMTP**
- 🔢 Unique OTP generation for every order
- 🧾 Detailed response logs for each delivery attempt
- 🔒 Secure configuration using externalized properties
- 🪶 DTO-driven clean architecture

---

## ⚙️ Tech Stack

| Component | Technology |
|------------|-------------|
| **Language** | Java 17+ |
| **Framework** | Spring Boot 3.x |
| **Database** | MySQL |
| **Libraries** | Lombok, ModelMapper, Spring Scheduler |
| **Email Service** | Gmail SMTP |
| **Messaging** | Twilio WhatsApp API |
| **API Docs** | SpringDoc OpenAPI (Swagger UI) |

---

## 📦 API Endpoint

### 🔹 Manual Trigger
| Method | Endpoint | Description |
|:------:|-----------|-------------|
| `POST` | `/api/v1/notifications/sendDeliveryNotifications` | Manually triggers the sending of delivery notifications |

#### ✅ Example Response:
```json
{
  "status": 200,
  "message": "Delivery notifications sent successfully",
  "data": {
    "date": "2025-11-03",
    "totalOrders": 5,
    "responses": [
      {
        "success": true,
        "channel": "EMAIL",
        "message": "Email sent successfully to user@example.com"
      },
      {
        "success": true,
        "channel": "WHATSAPP",
        "message": "WhatsApp sent successfully to +919876543210"
      }
    ]
  }
}


## 🗄️ Database Configuration

Follow these steps to configure the MySQL database connection for the Notification API:

### 1️⃣ Create Database
Open MySQL Workbench or Command Line and run:
```sql
CREATE DATABASE e_commerce;

# ===========================
# 🗄️ Database Configuration
# ===========================
spring.datasource.url=jdbc:mysql://localhost:3306/e_commerce
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# Hibernate Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

💬 Twilio WhatsApp Configuration

This section explains how to set up and connect your Twilio account for sending WhatsApp notifications.

1️⃣ Create a Twilio Account

Go to https://www.twilio.com/
 and create a free account.

2️⃣ Get Twilio Sandbox Number

Once logged in:

Go to Messaging → Try it out → Send a WhatsApp message

You’ll get a sandbox number like +14155238886

3️⃣ Join the WhatsApp Sandbox

From your WhatsApp, send the given join code (for example join bright-eagle) to the sandbox number.

4️⃣ Get Twilio Credentials

From your Twilio Dashboard:

Copy your Account SID

Copy your Auth Token

Example:

Account SID: ACxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
Auth Token: xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx

5️⃣ Update Twilio Properties

Edit src/main/resources/application.properties and update:

# ===========================
# 💬 Twilio WhatsApp Configuration
# ===========================
twilio.accountSid=ACxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
twilio.authToken=xxxxxxxxxxxxxxxxxxxxxxxxxxxxx
twilio.whatsapp.from=whatsapp:+14155238886

Add and verify the WhatsApp number where you want to receive notifications

⚠️ Note:
Twilio Trial Accounts can only send WhatsApp messages to verified numbers.

🚀 Once Configured

✅ The application will:

Automatically send delivery notifications every day at 7 AM, including delivery OTPs.

Use both Email and WhatsApp for customer notifications.

🧭 Manual Trigger (For Testing or Immediate Delivery):
You can manually trigger the notification process using the following API endpoint:

POST /api/v1/notifications/sendDeliveryNotifications


Example:

curl -X POST http://localhost:8088/api/v1/notifications/sendDeliveryNotifications


This will send WhatsApp and Email notifications immediately for all orders scheduled for delivery on the current date.

✅ Summary

Database stores order and customer information.

Twilio handles WhatsApp notifications.

EmailService handles email delivery.

Notifications can be sent automatically (via scheduler) or manually (via API).

📘 You’re all set!
Once both configurations are complete, start your Spring Boot application and verify that notifications are sent successfully.
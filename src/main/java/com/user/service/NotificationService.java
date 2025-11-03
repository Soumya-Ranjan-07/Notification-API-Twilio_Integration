package com.user.service;

import com.user.dto.DeliveryNotificationResultDTO;
import com.user.dto.NotificationDTO;
import com.user.dto.NotificationResponseDTO;
import com.user.entity.Order;

import java.time.LocalDate;
import java.util.List;

public interface NotificationService {

//	Find orders scheduled for delivery on given date
    List<Order> findOrdersByDeliveryDate(LocalDate deliveryDate);

//    Generate OTP for delivery confirmation
    String generateOTP();

//    Build notification DTO from order & customer
    NotificationDTO prepareNotification(Order order, String otp);

//    Send email notification with OTP using JavaMailSender
    NotificationResponseDTO sendEmailNotification(NotificationDTO notificationDTO);

//    Send WhatsApp notification with OTP using Twilio
    NotificationResponseDTO sendWhatsAppNotification(NotificationDTO notificationDTO);

//    Scheduled job to send delivery notifications at 7 AM daily
    DeliveryNotificationResultDTO sendDeliveryNotifications();
}

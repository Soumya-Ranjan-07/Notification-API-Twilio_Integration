package com.user.service.impl;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import com.user.config.EmailService;
import com.user.dto.DeliveryNotificationResultDTO;
import com.user.dto.NotificationDTO;
import com.user.dto.NotificationResponseDTO;
import com.user.entity.Order;
import com.user.repository.OrderRepository;
import com.user.service.NotificationService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
@Transactional
public class NotificationServiceImpl implements NotificationService {

    private final OrderRepository orderRepository;
    private final EmailService emailService;
    private final ModelMapper modelMapper;

    @Value("${twilio.accountSid}")
    private String twilioAccountSid;

    @Value("${twilio.authToken}")
    private String twilioAuthToken;

    @Value("${twilio.whatsapp.from}")
    private String twilioWhatsAppFrom;

    @Override
    public List<Order> findOrdersByDeliveryDate(LocalDate deliveryDate) {
        LocalDateTime start = deliveryDate.atStartOfDay();
        LocalDateTime end = deliveryDate.atTime(23, 59, 59);
        return orderRepository.findByDeliveryDateBetween(start, end);
    }

    @Override
    public String generateOTP() {
        return String.valueOf(100000 + new Random().nextInt(900000));
    }

    @Override
    public NotificationDTO prepareNotification(Order order, String otp) {
        NotificationDTO dto = modelMapper.map(order.getCustomer(), NotificationDTO.class);
        dto.setOrderId(order.getOrderId());

        String message = String.format(
                "📦 Delivery Notification 📦\n\n" +
                "Hello %s,\n\n" +
                "Your order #%s is scheduled for delivery today.\n" +
                "🆔 Order ID: %d\n" +
                "💰 Total Amount: ₹%.2f\n" +
                "🛒 Items: %d\n\n" +
                "🔑 Your Delivery OTP is: %s\n\n" +
                "Thank you for shopping with us! 🛍️",
                order.getCustomer().getName(),
                order.getOrderTrackingNum(),
                order.getOrderId(),
                order.getTotalPrice(),
                order.getTotalQuantity(),
                otp
        );

        dto.setOtp(otp);
        dto.setMessage(message);
        return dto;
    }

    @Override
    public NotificationResponseDTO sendEmailNotification(NotificationDTO notificationDTO) {
        try {
            // Plain text email to preserve line breaks
            boolean sent = emailService.sendEmail(
                    "Delivery OTP for Order #" + notificationDTO.getOrderId(),
                    notificationDTO.getMessage(),
                    notificationDTO.getCustomerEmail()
            );

            if (sent) {
                return new NotificationResponseDTO(true, "EMAIL",
                        "Email sent successfully to " + notificationDTO.getCustomerEmail());
            } else {
                return new NotificationResponseDTO(false, "EMAIL",
                        "Failed to send email to " + notificationDTO.getCustomerEmail());
            }

        } catch (Exception e) {
            return new NotificationResponseDTO(false, "EMAIL",
                    "Failed to send email: " + e.getMessage());
        }
    }

    @Override
    public NotificationResponseDTO sendWhatsAppNotification(NotificationDTO notificationDTO) {
        try {
            Twilio.init(twilioAccountSid, twilioAuthToken);

            String phoneNumber = notificationDTO.getCustomerPhone();
            if (!phoneNumber.startsWith("+")) {
                phoneNumber = "+91" + phoneNumber;
            }

            Message.creator(
                    new PhoneNumber("whatsapp:" + phoneNumber),
                    new PhoneNumber(twilioWhatsAppFrom),
                    notificationDTO.getMessage()
            ).create();

            return new NotificationResponseDTO(true, "WHATSAPP",
                    "WhatsApp sent successfully to " + phoneNumber);

        } catch (Exception e) {
            return new NotificationResponseDTO(false, "WHATSAPP",
                    "Failed to send WhatsApp: " + e.getMessage());
        }
    }

    @Override
    @Scheduled(cron = "0 0 7 * * *") // every day at 7 AM
    public DeliveryNotificationResultDTO sendDeliveryNotifications() {
        List<Order> orders = findOrdersByDeliveryDate(LocalDate.now());
        List<NotificationResponseDTO> responses = new ArrayList<>();

        for (Order order : orders) {
            String otp = generateOTP();
            NotificationDTO dto = prepareNotification(order, otp);

            responses.add(sendEmailNotification(dto));
            responses.add(sendWhatsAppNotification(dto));

            order.setDeliveryOtp(otp);
            orderRepository.save(order);
        }

        return new DeliveryNotificationResultDTO(
                LocalDate.now().toString(),
                orders.size(),
                responses
        );
    }
}

package com.user.rest;

import com.user.dto.*;
import com.user.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

//    Trigger delivery notifications manually
    @PostMapping("/sendDeliveryNotifications")
    public ResponseEntity<ApiResponse<DeliveryNotificationResultDTO>> sendDeliveryNotifications() {
        DeliveryNotificationResultDTO result = notificationService.sendDeliveryNotifications();
        return ResponseEntity.ok(
                new ApiResponse<>(HttpStatus.OK.value(),
                        "Delivery notifications sent successfully",
                        result)
        );
    }
}

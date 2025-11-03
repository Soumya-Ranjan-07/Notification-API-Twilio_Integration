package com.user.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryNotificationResultDTO {
    private String date;
    private int totalOrders;
    private List<NotificationResponseDTO> responses;
}

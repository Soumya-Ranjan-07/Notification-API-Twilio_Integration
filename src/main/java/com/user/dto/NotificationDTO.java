package com.user.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NotificationDTO {
    private Integer orderId;
    private String customerName;
    private String customerEmail;
    private String customerPhone;
    private String message;
    private String otp;
}

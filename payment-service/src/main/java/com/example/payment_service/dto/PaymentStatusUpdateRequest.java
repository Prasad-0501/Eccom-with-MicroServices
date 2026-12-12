package com.example.payment_service.dto;

import com.example.payment_service.Enum.PaymentStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentStatusUpdateRequest {
@NotNull private PaymentStatus paymentStatus;
}
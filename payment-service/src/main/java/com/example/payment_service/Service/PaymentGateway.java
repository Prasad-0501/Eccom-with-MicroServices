package com.example.payment_service.Service;

import com.example.payment_service.dto.GatewayOrderResponse;
import com.razorpay.RazorpayException;

import java.math.BigDecimal;

public interface PaymentGateway {

    GatewayOrderResponse createOrder(String orderId, BigDecimal amount) throws RazorpayException;

}

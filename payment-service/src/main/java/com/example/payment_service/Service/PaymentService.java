package com.example.payment_service.Service;

import com.example.payment_service.Enum.PaymentStatus;
import com.example.payment_service.Exception.PaymentNotFoundException;
import com.example.payment_service.dto.PaymentResponse;
import com.example.payment_service.dto.PaymentStatusUpdateRequest;
import com.example.payment_service.dto.RequestPayment;
import com.example.payment_service.entity.Payment;
import com.example.payment_service.util.TransactionGenerator;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import  com.example.payment_service.repo.PaymentRepo;


@Service
@AllArgsConstructor
@Transactional
public class PaymentService {


    private final PaymentRepo paymentRepository;

    public PaymentResponse create(RequestPayment request){
        Payment payment =  Payment.builder().orderId(request.getOrderId())
                .amount(request.getAmount())
                .paymentMethod(request.getPaymentMethod())
                .paymentStatus(PaymentStatus.PENDING)
                .transactionId(TransactionGenerator.generate()).build();
        Payment savedPayment = paymentRepository.save(payment);
        return mapToResponse(savedPayment);
    }


    public PaymentResponse getPaymentByOrderId(String orderId) {
        Payment payment = paymentRepository.findByOrderId(orderId).orElseThrow(()-> new PaymentNotFoundException("Payment not found for this orderid "+orderId));
        return mapToResponse(payment);
    }

    public PaymentResponse updatePaymentStatus(Long PaymentId, PaymentStatusUpdateRequest request) {

        Payment payment = paymentRepository.findById(PaymentId).orElseThrow(()-> new PaymentNotFoundException("payment not found with id "+PaymentId));
        payment.setPaymentStatus(request.getPaymentStatus());
        paymentRepository.save(payment);
        return mapToResponse(payment);
    }


    private PaymentResponse mapToResponse(Payment payment) {
        return new PaymentResponse(payment.getId(),
                payment.getOrderId(),
                payment.getAmount(),
                payment.getPaymentStatus(),
                payment.getTransactionId());
    }


}

package com.example.payment_service.repo;

import java.util.Optional;

import com.example.payment_service.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface PaymentRepo extends JpaRepository<Payment, Long>{
	Optional<Payment> findByOrderId(String orderId);
	Optional<Payment> findByTransactionId(String transactionId);
	Optional<Payment> findByGatewayOrderId(String gatewayOrderId);
}
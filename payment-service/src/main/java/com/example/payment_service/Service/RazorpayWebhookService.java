package com.example.payment_service.Service;

import com.example.payment_service.Client.InventoryClient;
import com.example.payment_service.Client.OrderClient;
import com.example.payment_service.Enum.PaymentStatus;
import com.example.payment_service.entity.Payment;
import com.example.payment_service.repo.PaymentRepo;
import com.razorpay.Utils;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.logging.Log;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j  // study
public class RazorpayWebhookService {

    private final PaymentRepo paymentRepo;
    private final OrderClient orderClient;
    private final InventoryClient inventoryClient;

    @Value("${razorpay.webhook-secret}")
    private String webhookSecret;


    public void processWebhook(String signature,String payload) {
        verifySignature(signature, payload);
        JSONObject event = new JSONObject(payload);
        String eventType = event.getString("event");
        log.info("Received RazorpayWebhook event ", eventType);

        switch (eventType) {
            case "payment.captured" -> handlePaymentSuccess(event);
            case "payment.failed" -> handlePaymentFailure(event);
            default -> log.warn("unhandled razorpay event ", eventType);

        }
    }

        private void handlePaymentSuccess(JSONObject event) {
            JSONObject paymentEntity = extractPaymentEntity(event);
            String razorpayOrderId = paymentEntity.getString("order_id");
            String razorpayPaymentId = paymentEntity.getString("id");
            Payment payment =  paymentRepo.findByGatewayOrderId(razorpayOrderId).orElseThrow(() -> new IllegalStateException("Payment not found for Razorpay orderId"));
            payment.setPaymentStatus(PaymentStatus.SUCCESS);
            payment.setGatewayPaymentId(razorpayPaymentId);
            paymentRepo.save(payment);
            orderClient.confirmOrder(payment.getOrderId());
            inventoryClient.commitInventory(payment.getOrderId());
        }

        private void handlePaymentFailure(JSONObject event) {
            JSONObject paymentEntity =  extractPaymentEntity(event);
            String razorpayOrderId =  paymentEntity.getString("order_id");
            Payment payment =  paymentRepo.findByGatewayOrderId(razorpayOrderId).orElseThrow(()-> new IllegalStateException("Payment not found for this razorpay order id"));
            payment.setPaymentStatus(PaymentStatus.FAILD);
            paymentRepo.save(payment);
            inventoryClient.rollbackInventory(payment.getOrderId());
            orderClient.failOrder(payment.getOrderId());
        }

        private JSONObject extractPaymentEntity(JSONObject event) {
            return event.getJSONObject("payload")
                    .getJSONObject("payment")
                    .getJSONObject("entity");
        }



    private void verifySignature(String signauture,String payload) {

        try {
            Utils.verifyWebhookSignature(payload, signauture, webhookSecret);
        } catch (Exception e) {
        log.error("invalid razorpay webhook signauture");
        throw new SecurityException("invalid razorpay webhook signauture");
        }

    }
}

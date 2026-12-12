package com.example.payment_service.Config;

import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RazorpayConfig {
@Value("${razorpay.key}")
    private String key;

@Value("${razorpay.secret}")
    private String secret;


//RazorpayCLient is provided by the razorpay to java
//    it acts as bridge between java and razorpay

@Bean
public RazorpayClient razorpayClient() throws RazorpayException{
    return  new RazorpayClient(key,secret);
}


}

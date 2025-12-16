package com.myproject.payment_service.service;

import com.myproject.payment_service.entity.Payment;
import com.myproject.payment_service.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.UUID;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    public Payment savePayment(Payment payment){
        payment.setPaymentStatus(paymentProcessing());
        payment.setTransactionId(UUID.randomUUID().toString());
        return paymentRepository.save(payment);
    }

    public String paymentProcessing(){
        //Third party api call for payment...
        return new Random().nextBoolean()?"success":"failed";
    }

    public Payment findOrderHistory(int orderId) {
        return paymentRepository.findByOrderId(orderId);
    }
}

package com.myproject.payment_service.controller;

import com.myproject.payment_service.entity.Payment;
import com.myproject.payment_service.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/doPayment")
    public Payment doPayment(@RequestBody Payment payment){
        return paymentService.savePayment(payment);
    }

    @GetMapping("/{orderId}")
    public Payment orderHistory(@PathVariable int orderId){
        return paymentService.findOrderHistory(orderId);
    }
}

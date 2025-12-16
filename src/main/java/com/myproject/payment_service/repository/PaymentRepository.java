package com.myproject.payment_service.repository;

import com.myproject.payment_service.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment,Integer> {
    public Payment findByOrderId(int orderId);
}

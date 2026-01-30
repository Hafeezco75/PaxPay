package com.paxpay.payment.data.repositories;

import com.paxpay.payment.data.models.Payment;
import com.paxpay.payment.data.models.PaymentStatus;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;


public interface PaymentRepository extends JpaRepository<Payment, Long> {


    Optional<Payment> findByCustomerIdAndStatus(@Param("customer_id") Long customerId, @Param("status") PaymentStatus status);
}

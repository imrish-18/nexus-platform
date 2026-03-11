package com.payment.adapter.out;

import com.payment.model.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataPaymentRepository
        extends JpaRepository<PaymentEntity,String> {
}

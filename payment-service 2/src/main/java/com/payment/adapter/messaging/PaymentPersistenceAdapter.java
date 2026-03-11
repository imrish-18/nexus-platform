package com.payment.adapter.messaging;

import com.payment.adapter.out.SpringDataPaymentRepository;
import com.payment.mapper.PaymentMapper;
import com.payment.model.Payment;
import com.payment.port.out.PaymentRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentPersistenceAdapter
        implements PaymentRepositoryPort {

    private final SpringDataPaymentRepository repository;

    @Override
    public void save(Payment payment){

        repository.save(
                PaymentMapper.toEntity(payment)
        );
    }
}

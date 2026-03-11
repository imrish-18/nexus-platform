package com.payment.service;

import com.payment.adapter.messaging.PaymentEventPublisher;
import com.payment.model.Payment;
import com.payment.port.in.ProcessPaymentUseCase;
import com.payment.port.out.PaymentRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Random;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ProcessPaymentService implements ProcessPaymentUseCase {

    private final PaymentRepositoryPort repository;
    private final PaymentEventPublisher publisher;

    @Override
    public void processPayment(String orderId,
                               double amount){

        String paymentId = UUID.randomUUID().toString();

        Payment payment =
                new Payment(paymentId,orderId,amount);

        boolean paymentSuccess = simulatePayment();

        if(paymentSuccess){

            payment.markCompleted();
            repository.save(payment);

            publisher.publishPaymentCompleted(payment);

        }else{

            payment.markFailed();
            repository.save(payment);

            publisher.publishPaymentFailed(payment);
        }
    }

    private boolean simulatePayment(){

        return new Random().nextBoolean();
    }
}

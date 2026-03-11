package com.payment.port.in;


public interface ProcessPaymentUseCase {

    void processPayment(String orderId,
                        double amount);
}

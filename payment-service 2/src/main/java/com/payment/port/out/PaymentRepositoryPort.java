package com.payment.port.out;

import com.payment.model.Payment;

public interface PaymentRepositoryPort {

    void save(Payment payment);
}

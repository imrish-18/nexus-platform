package com.payment.mapper;

import com.payment.model.Payment;
import com.payment.model.PaymentEntity;

public class PaymentMapper {

    public static PaymentEntity toEntity(Payment payment){

        PaymentEntity entity = new PaymentEntity();

        entity.setPaymentId(payment.getPaymentId());
        entity.setOrderId(payment.getOrderId());
        entity.setAmount(payment.getAmount());
        entity.setStatus(payment.getStatus().name());

        return entity;
    }
}

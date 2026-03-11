package com.payment.model;

import lombok.Getter;

@Getter
public class Payment {

    private String paymentId;
    private String orderId;
    private double amount;
    private PaymentStatus status;

    public Payment(String paymentId,
                   String orderId,
                   double amount){

        this.paymentId = paymentId;
        this.orderId = orderId;
        this.amount = amount;
        this.status = PaymentStatus.PENDING;
    }

    public void markCompleted(){
        this.status = PaymentStatus.COMPLETED;
    }

    public void markFailed(){
        this.status = PaymentStatus.FAILED;
    }
}

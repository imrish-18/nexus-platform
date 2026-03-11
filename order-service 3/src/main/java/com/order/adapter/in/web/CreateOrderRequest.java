package com.order.adapter.in.web;

import lombok.Data;

@Data
public class CreateOrderRequest {

    private String productId;
    private double amount;
}
package com.order.adapter.out.persistance;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="orders")
@Data
public class OrderEntity {

    @Id
    private String id;

    private String userId;
    private String productId;
    private double amount;
    private String status;
}
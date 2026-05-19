package edu.bbte.lbpe_order_service.dto;

import lombok.Data;

@Data
public class CreateOrderRequest {
    private String product;
    private int amount;
}

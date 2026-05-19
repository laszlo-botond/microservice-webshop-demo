package edu.bbte.lbpe_order_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
public class UserOrder {

    @Id
    @GeneratedValue
    private Long id;

    private String product;
    private int amount;

    private String status; // TODO: Maybe enum class for: PENDING, CONFIRMED, CANCELLED
}

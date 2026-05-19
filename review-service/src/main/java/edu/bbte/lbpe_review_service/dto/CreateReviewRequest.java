package edu.bbte.lbpe_review_service.dto;

import lombok.Data;

@Data
public class CreateReviewRequest {
    String product;
    Integer rating;
    String comment;
}
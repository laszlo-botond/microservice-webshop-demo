package edu.bbte.lbpe_review_service.controller;

import edu.bbte.lbpe_review_service.dto.CreateReviewRequest;
import edu.bbte.lbpe_review_service.events.ReviewCreatedEvent;
import edu.bbte.lbpe_review_service.messaging.ReviewEventPublisher;
import edu.bbte.lbpe_review_service.model.Review;
import edu.bbte.lbpe_review_service.repo.ReviewRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reviews")
@CrossOrigin("*")
public class ReviewController {

    private final ReviewRepository repository;
    private final ReviewEventPublisher publisher;

    public ReviewController(
            ReviewRepository repository,
            ReviewEventPublisher publisher
    ) {
        this.repository = repository;
        this.publisher = publisher;
    }

    @GetMapping
    public List<Review> all() {
        return repository.findAll();
    }

    @PostMapping
    public Review create(
            @RequestBody CreateReviewRequest request
    ) {
        Review review = new Review();
        review.setRating(request.getRating());
        review.setComment(request.getComment());
        review.setProduct(request.getProduct());
        review.setStatus("PENDING");

        if (repository.existsByProduct(request.getProduct())) {
            // felulirja a regit
            review.setId(repository.findByProduct(request.getProduct()).getId());
        }

        review = repository.save(review);

        publisher.publishReviewCreated(
                new ReviewCreatedEvent(
                        review.getId(),
                        review.getProduct()
                )
        );

        return review;
    }
}

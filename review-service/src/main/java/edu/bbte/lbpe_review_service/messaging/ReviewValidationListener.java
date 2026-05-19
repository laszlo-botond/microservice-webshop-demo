package edu.bbte.lbpe_review_service.messaging;

import edu.bbte.lbpe_review_service.events.ReviewValidationResultEvent;
import edu.bbte.lbpe_review_service.model.Review;
import edu.bbte.lbpe_review_service.repo.ReviewRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

@Slf4j
@Component
public class ReviewValidationListener {

    private final ReviewRepository repository;

    public ReviewValidationListener(
            ReviewRepository repository
    ) {
        this.repository = repository;
    }

    @RabbitListener(queues = "review.validation.result.queue")
    public void handle(
            ReviewValidationResultEvent event
    ) {

        log.info("[Messaging] RECEIVED: Review Validation Result Event - {}", event);

        try {
            Review review = repository
                    .findById(event.reviewId())
                    .orElseThrow();

            if (event.approved()) {
                review.setStatus("APPROVED");
            } else {
                review.setStatus("REJECTED");
            }

            repository.save(review);
        } catch (NoSuchElementException e) {
            // nothing ever happens
        }
    }
}

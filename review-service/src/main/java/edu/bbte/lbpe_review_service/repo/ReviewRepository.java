package edu.bbte.lbpe_review_service.repo;

import edu.bbte.lbpe_review_service.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReviewRepository
        extends JpaRepository<Review, Long> {

    boolean existsByProduct(String product);
    Review findByProduct(String product);
}

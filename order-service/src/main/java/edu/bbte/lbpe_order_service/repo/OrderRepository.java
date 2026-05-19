package edu.bbte.lbpe_order_service.repo;

import edu.bbte.lbpe_order_service.model.UserOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<UserOrder, Long> {

    boolean existsByProductAndStatus(
            String product,
            String status
    );

}

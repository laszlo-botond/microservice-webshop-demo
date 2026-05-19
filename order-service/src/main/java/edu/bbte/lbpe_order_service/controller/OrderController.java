package edu.bbte.lbpe_order_service.controller;

import edu.bbte.lbpe_order_service.dto.CreateOrderRequest;
import edu.bbte.lbpe_order_service.messaging.OrderEventPublisher;
import edu.bbte.lbpe_order_service.repo.OrderRepository;
import edu.bbte.lbpe_order_service.model.UserOrder;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderRepository repo;
    private final OrderEventPublisher publisher;

    public OrderController(OrderRepository repo, OrderEventPublisher publisher) {
        this.repo = repo;
        this.publisher = publisher;
    }

    @PostMapping
    public UserOrder create(@RequestBody CreateOrderRequest req) {

        UserOrder order = new UserOrder();
        order.setProduct(req.getProduct());
        order.setAmount(req.getAmount());
        order.setStatus("PENDING");

        order = repo.save(order);

        publisher.publishOrderCreated(order);

        return order;
    }

    @GetMapping
    public Collection<UserOrder> getAll() {
        return repo.findAll();
    }
}

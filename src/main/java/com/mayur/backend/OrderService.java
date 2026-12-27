package com.mayur.backend;

import java.util.Collection;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class OrderService {
    private static final Logger log =
            LoggerFactory.getLogger(OrderService.class);

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    // Create order
    public Order place(OrderRequest r) {

        log.info("Placing {} order at price {}", r.type(), r.price());

        return repository.save(
                new Order(r.type(), r.price(), r.quantity())
        );
    }
    // Get all orders
    public Collection<Order> all() {
        return repository.findAll();
    }

    // Get one order
    public Order one(int id) {
        return repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Order not found"
                )
        );
    }

    // Update order
    public Order update(int id, OrderUpdateRequest request) {

        validate(request.price(), request.quantity());

        Order order = one(id);

        order.setPrice(request.price());
        order.setQuantity(request.quantity());

        return repository.save(order);
    }

    // Delete order
    public void delete(int id) {

        one(id); // Check whether order exists

        repository.delete(id);
    }

    public List<Order> byUser(int userId) {
        return repository.findByUserId(userId);
    }

    // Common validation
    private void validate(double price, int quantity) {

        if (price <= 0 || quantity <= 0) {
            throw new InvalidOrderException(
                    "Price and quantity must be positive"
            );
        }
    }
}
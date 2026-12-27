package com.mayur.backend;

import java.util.Collection;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    // Create order
    public Order place(OrderRequest request) {

        validate(request.price(), request.quantity());

        return repository.create(
                request.type(),
                request.price(),
                request.quantity()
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

        Order existingOrder = one(id);

        Order updatedOrder = new Order(
                id,
                existingOrder.getType(),
                request.price(),
                request.quantity()
        );

        return repository.update(updatedOrder);
    }

    // Delete order
    public void delete(int id) {

        one(id); // Check whether order exists

        repository.delete(id);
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
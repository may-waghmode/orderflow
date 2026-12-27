package com.mayur.backend;

import java.util.Collection;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    // Create order
    @PostMapping("/orders")
    @ResponseStatus(HttpStatus.CREATED)
    public Order add(@Valid @RequestBody OrderRequest request) {
        return service.place(request);
    }

    // Get all orders
    @GetMapping("/orders")
    public Collection<Order> all() {
        return service.all();
    }

    // Get one order
    @GetMapping("/orders/{id}")
    public Order one(@PathVariable int id) {
        return service.one(id);
    }

    // Update order
    @PutMapping("/orders/{id}")
    public Order update(
            @PathVariable int id,
            @Valid @RequestBody OrderUpdateRequest request) {

        return service.update(id, request);
    }

    // Delete order
    @DeleteMapping("/orders/{id}")
    public String delete(@PathVariable int id) {

        service.delete(id);

        return "Order deleted successfully";
    }

    @GetMapping("/users/{id}/orders")
    public List<Order> userOrders(@PathVariable int id) {
        return service.byUser(id);
    }
}
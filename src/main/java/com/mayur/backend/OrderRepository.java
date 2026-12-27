package com.mayur.backend;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {

    private final Map<Integer, Order> orders =
            new ConcurrentHashMap<>();

    private final AtomicInteger ids = new AtomicInteger();

    // Create order
    public Order create(OrderType type, double price, int quantity) {

        Order order = new Order(
                ids.incrementAndGet(),
                type,
                price,
                quantity
        );

        orders.put(order.getId(), order);

        return order;
    }

    // Find all orders
    public Collection<Order> findAll() {
        return orders.values();
    }

    // Find one order
    public Optional<Order> findById(int id) {
        return Optional.ofNullable(orders.get(id));
    }

    // Update order
    public Order update(Order order) {
        orders.put(order.getId(), order);
        return order;
    }

    // Delete order
    public void delete(int id) {
        orders.remove(id);
    }
}
package com.mayur.backend;

import java.util.*;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class OrderController {

    private Map<Integer, Order> orders = new HashMap<>();
    private int nextId = 1;

    @PostMapping("/orders")
    @ResponseStatus(HttpStatus.CREATED)
    public Order add(@RequestBody OrderRequest request) {

        if (request.price() <= 0 || request.quantity() <= 0) {
            throw new InvalidOrderException(
                    "Price and quantity must be positive"
            );
        }

        Order order = new Order(
                nextId,
                request.type(),
                request.price(),
                request.quantity()
        );

        orders.put(nextId, order);
        nextId++;

        return order;
    }

    @GetMapping("/orders")
    public Collection<Order> all() {
        return orders.values();
    }

    @GetMapping("/orders/{id}")
    public Order one(@PathVariable int id) {
        return orders.get(id);
    }

    @DeleteMapping("/orders/{id}")
    public String deleteOrder(@PathVariable int id) {

        Order order = orders.remove(id);

        if (order == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Order not found"
            );
        }

        return "Order deleted successfully";
    }
    @PutMapping("/orders/{id}")
    public Order updateOrder(
            @PathVariable int id,
            @RequestBody OrderRequest request) {

        Order order = orders.get(id);

        if (order == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Order not found"
            );
        }

        if (request.price() <= 0 || request.quantity() <= 0) {
            throw new InvalidOrderException(
                    "Price and quantity must be positive"
            );
        }

        Order updatedOrder = new Order(
                id,
                order.getType(),
                request.price(),
                request.quantity()
        );

        orders.put(id, updatedOrder);

        return updatedOrder;
    }

    @GetMapping("/match")
    public boolean match(@RequestParam int buyId,
                         @RequestParam int sellId) {

        Order buy = orders.get(buyId);
        Order sell = orders.get(sellId);

        MatchingRule rule = new PriceRule();

        return rule.matches(buy, sell);
    }
    @GetMapping("/orders/buys")
    public List<Order> buys() {

        return orders.values().stream()
                .filter(o -> o.getType() == OrderType.BUY)
                .sorted(Comparator.comparingDouble(Order::getPrice).reversed())
                .toList();
    }

}
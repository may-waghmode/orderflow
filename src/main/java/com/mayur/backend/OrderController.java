package com.mayur.backend;

import java.util.*;
import org.springframework.web.bind.annotation.*;

@RestController
public class OrderController {

    private Map<Integer, Order> orders = new HashMap<>();
    private int nextId = 1;

    @GetMapping("/orders/add")   // temporary: creating should use POST (Day 10)
    public Order add(@RequestParam OrderType type,
                     @RequestParam double price,
                     @RequestParam int quantity) {
        if (price <= 0 || quantity <= 0) {
            throw new InvalidOrderException(
                    "Price and quantity must be positive"
            );
        }
        Order order = new Order(nextId, type, price, quantity);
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
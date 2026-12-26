package com.mayur.backend;

public class Order {

    private int id;
    private OrderType type;
    private double price;
    private int quantity;

    public Order(int id, OrderType type, double price, int quantity) {
        this.id = id;
        this.type = type;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public OrderType getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }
}
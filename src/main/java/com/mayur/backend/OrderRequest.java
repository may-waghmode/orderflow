package com.mayur.backend;

public record OrderRequest(
        OrderType type,
        double price,
        int quantity
) {}
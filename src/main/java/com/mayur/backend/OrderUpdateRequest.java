package com.mayur.backend;

public record OrderUpdateRequest(
        double price,
        int quantity
) {}
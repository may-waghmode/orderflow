package com.mayur.backend;

import jakarta.validation.constraints.Positive;

public record OrderUpdateRequest(
        @Positive double price,
        @Positive int quantity
) {}
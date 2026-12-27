package com.mayur.backend;

import jakarta.validation.constraints.*;

public record OrderRequest(
        @NotNull OrderType type,
        @Positive double price,
        @Positive int quantity
) {}
package com.example;

import java.time.Instant;

public record StockMovement(
    Instant recordedAt,
    int quantityChange
) {}

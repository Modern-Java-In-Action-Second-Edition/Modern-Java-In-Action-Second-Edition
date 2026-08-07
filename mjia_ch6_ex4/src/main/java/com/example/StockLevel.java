package com.example;

import java.time.Instant;

public record StockLevel(
    Instant recordedAt,
    int quantity
) {}

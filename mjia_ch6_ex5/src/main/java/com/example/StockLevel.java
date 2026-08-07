package com.example;

import java.time.Instant;

record StockLevel(
    Instant recordedAt,
    int quantity
) {}

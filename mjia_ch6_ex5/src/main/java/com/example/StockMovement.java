package com.example;

import java.time.Instant;

record StockMovement(
    Instant recordedAt,
    int quantityChange
) {}

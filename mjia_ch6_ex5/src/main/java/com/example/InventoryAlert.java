package com.example;

import java.time.Instant;

record InventoryAlert(
    Instant recordedAt,
    int quantity,
    AlertType type
) {}

package com.example;

import java.math.BigDecimal;

public record OrderSummary(
        long orderCount,
        BigDecimal totalValue
) {}

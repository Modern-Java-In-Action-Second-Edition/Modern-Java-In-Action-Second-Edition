package com.example;

import java.math.BigDecimal;

public record Order(BigDecimal value, boolean isCompleted) {}

package com.example.md03.dto;

import java.math.BigDecimal;

public record OrderResponse(Long id, Long customerId, BigDecimal totalAmount, String status) {
}
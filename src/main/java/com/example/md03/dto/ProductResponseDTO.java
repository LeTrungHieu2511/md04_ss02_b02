package com.example.md03.dto;

import java.math.BigDecimal;

public record ProductResponseDTO(Long id, String name, BigDecimal sellPrice) {
}
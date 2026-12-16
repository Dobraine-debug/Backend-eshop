package se.yrgo.store.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CustomerOrderView(Long id, Long customerId, LocalDate orderDate, BigDecimal totalPrice, String status) {
}
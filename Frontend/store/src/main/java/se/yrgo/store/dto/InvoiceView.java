package se.yrgo.store.dto;

import java.math.BigDecimal;

public record InvoiceView(Long id, Long customerId, BigDecimal charge, String status) {
}

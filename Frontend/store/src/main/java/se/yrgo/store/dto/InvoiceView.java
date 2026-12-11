package se.yrgo.store.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record InvoiceView(Long id, Long customerId, BigDecimal charge, String status, LocalDate invoiceDate) {
}

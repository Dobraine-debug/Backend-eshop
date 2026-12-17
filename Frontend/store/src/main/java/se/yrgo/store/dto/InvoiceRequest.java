package se.yrgo.store.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record InvoiceRequest(Long customerId, BigDecimal charge, LocalDate invoiceDate, String status) {
}

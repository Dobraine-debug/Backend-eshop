package se.yrgo.store.dto;

import se.yrgo.store.controllers.orderdtos.SalesOrderLine;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record CustomerOrderView(Long id, Long customerId, LocalDate orderDate, BigDecimal totalPrice, String status, List<SalesOrderLine> orderLine) {
}
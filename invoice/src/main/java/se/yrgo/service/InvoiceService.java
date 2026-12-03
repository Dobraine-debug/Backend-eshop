package se.yrgo.service;

import se.yrgo.domain.Invoice;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface InvoiceService {
    List<Invoice> getAllInvoices();
    Invoice getInvoiceById(Long id);
    List<Invoice> findInvoicesByCustomerId(Long customerId);
    Invoice createNewInvoice(Invoice invoice);
    List<Invoice> getInvoiceByStatus(Invoice.InvoiceStatus status);
    Invoice updateInvoice(Long id, Invoice updatedInvoice);
    Invoice updateStatus(Long id, Invoice.InvoiceStatus status);
}

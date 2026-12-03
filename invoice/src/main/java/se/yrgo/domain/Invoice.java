package se.yrgo.domain;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private InvoiceStatus status;

    private BigDecimal charge;
    private LocalDate invoiceDate;
    private Long customerId;

    public Long getId() {
        return id;
    }

    public BigDecimal getCharge() { return charge; }
    public void setCharge(BigDecimal charge) { this.charge = charge; }

    public InvoiceStatus getStatus() { return status; }
    public void setStatus(InvoiceStatus status) { this.status = status; }

    public LocalDate getInvoiceDate() { return invoiceDate; }
    public void setInvoiceDate(LocalDate invoiceDate) { this.invoiceDate = invoiceDate; }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public Invoice(BigDecimal charge, InvoiceStatus status, LocalDate invoiceDate, Long customerId) {
        this.charge = charge;
        this.status = status;
        this.invoiceDate = invoiceDate;
        this.customerId = customerId;
    }

    public Invoice() {
    }

    public enum InvoiceStatus {PAID, PENDING, OVERDUE}
}

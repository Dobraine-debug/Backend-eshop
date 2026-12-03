package se.yrgo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import se.yrgo.domain.Invoice;
import se.yrgo.service.InvoiceService;

import java.util.List;

@RestController
@RequestMapping("/invoices")
public class InvoiceController {
    private final InvoiceService invoiceService;

    @Autowired
    public InvoiceController(InvoiceService invoiceService) { this.invoiceService = invoiceService; }

    @GetMapping
    public List<Invoice> getAllInvoices() {
        return invoiceService.getAllInvoices();
    }

    @GetMapping("/search/{id}")
    public Invoice getInvoiceById(@PathVariable Long id) {
       return invoiceService.getInvoiceById(id);
    }

    @GetMapping("/search/customer/{customerId}")
    public List<Invoice> findInvoicesByCustomerId(@PathVariable Long customerId) {
        return invoiceService.findInvoicesByCustomerId(customerId);
    }

    @PostMapping
    public Invoice createNewInvoice(@RequestBody Invoice invoice) {
        return invoiceService.createNewInvoice(invoice);
    }

    @GetMapping("/search/status/{status}")
    public List<Invoice> getInvoiceByStatus(@PathVariable Invoice.InvoiceStatus status) {
        return invoiceService.getInvoiceByStatus(status);
    }

    @PutMapping("/update/{id}")
    public Invoice updateInvoice(@PathVariable Long id, @RequestBody Invoice updatedInvoice) {
        return invoiceService.updateInvoice(id, updatedInvoice);
    }

    @PutMapping("/update-status/{id}")
    public Invoice updateStatus(@PathVariable Long id, @RequestParam Invoice.InvoiceStatus status) {
        return invoiceService.updateStatus(id, status);
    }
}

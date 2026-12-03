package se.yrgo.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;
import se.yrgo.data.InvoiceRepository;
import se.yrgo.domain.Invoice;
import se.yrgo.exception.CustomerNotFoundException;
import se.yrgo.exception.InvoiceNotFoundException;

import java.util.List;

@Service
public class InvoiceServiceImpl implements InvoiceService {
    private InvoiceRepository invoiceRepo;
    private final RestClient customerClient = RestClient.create("http://localhost:8080");

    public InvoiceServiceImpl(InvoiceRepository invoiceRepo) {
        this.invoiceRepo = invoiceRepo;
    }

    @Override
    public List<Invoice> getAllInvoices() {
        return invoiceRepo.findAll();
    }

    @Override
    public Invoice getInvoiceById(Long id) {
        return invoiceRepo.findById(id).orElseThrow(() -> new InvoiceNotFoundException(id));
    }

    @Override
    public List<Invoice> findInvoicesByCustomerId(Long customerId) {
        return invoiceRepo.getInvoicesByCustomerId(customerId);
    }

    @Override
    public Invoice createNewInvoice(Invoice invoice) {
        try {
            customerClient.get()
                    .uri("/customers/search/{id}", invoice.getCustomerId())
                    .retrieve()
                    .toBodilessEntity();
        } catch (HttpClientErrorException.NotFound e) {
            throw new CustomerNotFoundException(invoice.getCustomerId());
        } catch (ResourceAccessException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "Customer service is not available");
        }
        return invoiceRepo.save(invoice);
    }

    @Override
    public Invoice updateStatus(Long id, Invoice.InvoiceStatus status) {
        Invoice invoice = invoiceRepo.findById(id).orElseThrow(() -> new InvoiceNotFoundException(id));
        invoice.setStatus(status);
        return invoiceRepo.save(invoice);
    }

    @Override
    public List<Invoice> getInvoiceByStatus(Invoice.InvoiceStatus status) {
        return invoiceRepo.findByStatus(status);
    }

    @Override
    public Invoice updateInvoice(Long id, Invoice updatedInvoice) {
        Invoice invoice = invoiceRepo.findById(id).orElseThrow(() -> new InvoiceNotFoundException(id));

        if (updatedInvoice.getCharge() != null) invoice.setCharge(updatedInvoice.getCharge());
        if (updatedInvoice.getInvoiceDate() != null) invoice.setInvoiceDate(updatedInvoice.getInvoiceDate());
        if (updatedInvoice.getStatus() != null) invoice.setStatus(updatedInvoice.getStatus());

        return invoiceRepo.save(invoice);
    }
}

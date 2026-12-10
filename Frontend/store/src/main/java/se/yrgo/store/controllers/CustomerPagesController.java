package se.yrgo.store.controllers;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import se.yrgo.store.dto.CustomerView;
import se.yrgo.store.dto.InvoiceView;
import se.yrgo.store.service.CustomerDetailsService;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/customer")
public class CustomerPagesController {
    private final RestClient customerClient;
    private final RestClient invoiceClient;

    public CustomerPagesController(@Value("${customers.url}")String customersUrl,
                                   @Value("${invoice.url}")String invoiceUrl) {
        this.customerClient = RestClient.builder().baseUrl(customersUrl).build();
        this.invoiceClient = RestClient.builder().baseUrl(invoiceUrl).build();
    }

//    @GetMapping
//    public String chooseCustomer(Model model) {
//        List<CustomerView> customers = customerClient.get()
//                .uri("/customers")
//                .retrieve()
//                .body(new ParameterizedTypeReference<List<CustomerView>>() {});
//        model.addAttribute("customers", customers);
//        return "customer/select";
//    }
//
//    @PostMapping("/select")
//    public String loginCustomer(@RequestParam Long customerId, HttpSession session) {
//        session.setAttribute("customerId", customerId);
//        return "redirect:/customer/invoices";
//    }

    @GetMapping("/invoices")
    public String invoices(Principal principal, Model model) {
        CustomerDetailsService.CustomerLogin customer = customerClient.get()
                .uri("/customers/by-email?email={e}", principal.getName())
                .retrieve()
                .body(CustomerDetailsService.CustomerLogin.class);

        List<InvoiceView> invoices = invoiceClient.get()
                .uri("/invoices/customer/{id}", customer.id())
                .retrieve()
                .body(new ParameterizedTypeReference<List<InvoiceView>>() {});
        model.addAttribute("invoices", invoices);
        return "customer/invoices";
    }

    @PostMapping("/invoices/{id}/pay")
    public String payInvoice(@PathVariable Long id, Principal principal) {
        CustomerDetailsService.CustomerLogin customer = customerClient.get()
                .uri("/customers/by-email?email={e}", principal.getName())
                        .retrieve()
                .body(CustomerDetailsService.CustomerLogin.class);

        InvoiceView invoice = invoiceClient.get()
                .uri("/invoices/{id}", id)
                .retrieve()
                .body(InvoiceView.class);

        if (invoice != null && customer.id().equals(invoice.customerId())) {
            invoiceClient.put()
                    .uri("/invoices/update-status/{id}?status=PAID", id)
                    .retrieve()
                    .toBodilessEntity();
        }

        return "redirect:/customer/invoices";
    }
}

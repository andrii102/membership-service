package dre.membership.controller;

import dre.membership.dto.InvoiceDTO;
import dre.membership.dto.CreateInvoiceRequest;
import dre.membership.service.InvoiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/invoices")
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class InvoiceController {
    private final InvoiceService invoiceService;

    @GetMapping("/{id}")
    public ResponseEntity<InvoiceDTO> getById(@PathVariable Long id) {
        InvoiceDTO invoice = invoiceService.getById(id);
        return ResponseEntity.ok(invoice);
    }

    @GetMapping
    public ResponseEntity<List<InvoiceDTO>> getAll() {
        return ResponseEntity.ok(invoiceService.getAll());
    }

    @PostMapping
    public ResponseEntity<InvoiceDTO> create(@Valid @RequestBody CreateInvoiceRequest request) {
        InvoiceDTO created = invoiceService.createInvoice(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<InvoiceDTO>> getUserInvoices(@PathVariable Long userId) {
        List<InvoiceDTO> invoices = invoiceService.getUserInvoices(userId);
        return ResponseEntity.ok(invoices);
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<InvoiceDTO> cancelInvoice(@PathVariable("id") Long invoiceId) {
        InvoiceDTO cancelledInvoice = invoiceService.cancelInvoice(invoiceId);
        return ResponseEntity.ok(cancelledInvoice);
    }
}

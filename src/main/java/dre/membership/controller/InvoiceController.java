package dre.membership.controller;

import dre.membership.dto.CreateInvoiceRequest;
import dre.membership.dto.InvoiceDTO;
import dre.membership.dto.payments.PaymentHistoryDTO;
import dre.membership.service.InvoiceService;
import dre.membership.service.PaymentHistoryService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/invoices")
@RequiredArgsConstructor
public class InvoiceController {
    private final InvoiceService invoiceService;
    private final PaymentHistoryService paymentHistoryService;

    @GetMapping("/{id}")
    public ResponseEntity<InvoiceDTO> getById(
            @PathVariable @Positive(message = "Invoice ID must be a positive number") Long id) {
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

    @PostMapping("/{id}/cancel")
    public ResponseEntity<InvoiceDTO> cancelInvoice(
            @PathVariable("id") @Positive(message = "Invoice ID must be a positive number") Long invoiceId) {
        InvoiceDTO cancelledInvoice = invoiceService.cancelInvoice(invoiceId);
        return ResponseEntity.ok(cancelledInvoice);
    }

    @GetMapping("/{invoiceId}/payment-history")
    public ResponseEntity<List<PaymentHistoryDTO>> getInvoicePaymentHistory(
            @PathVariable @Positive(message = "Invoice ID must be a positive number") Long invoiceId) {
        List<PaymentHistoryDTO> histories = paymentHistoryService.getHistoriesForInvoice(invoiceId).stream()
                .map(history -> PaymentHistoryDTO.builder()
                        .id(history.getId())
                        .invoiceId(history.getInvoice().getId())
                        .userId(history.getUser().getId())
                        .amountPaid(history.getAmountPaid())
                        .paymentDate(history.getPaymentDate())
                        .paymentMethod(history.getPaymentMethod())
                        .status(history.getStatus())
                        .build())
                .toList();
        return ResponseEntity.ok(histories);
    }
}

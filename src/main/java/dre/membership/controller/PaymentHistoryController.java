package dre.membership.controller;

import dre.membership.dto.payments.PaymentHistoryDTO;
import dre.membership.service.PaymentHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payment-history")
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class PaymentHistoryController {
    private final PaymentHistoryService paymentHistoryService;

    @GetMapping("/{id}")
    public ResponseEntity<PaymentHistoryDTO> getById(@PathVariable Long id) {
        PaymentHistoryDTO paymentHistory = paymentHistoryService.getById(id);
        return ResponseEntity.ok(paymentHistory);
    }

    @GetMapping
    public ResponseEntity<List<PaymentHistoryDTO>> getAll() {
        return ResponseEntity.ok(paymentHistoryService.getAll());
    }

    @GetMapping("/invoices/{invoiceId}")
    public ResponseEntity<List<PaymentHistoryDTO>> getHistoriesForInvoice(@PathVariable Long invoiceId) {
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

    @GetMapping("/users/{userId}")
    public ResponseEntity<List<PaymentHistoryDTO>> getHistoriesForUser(@PathVariable Long userId) {
        List<PaymentHistoryDTO> histories = paymentHistoryService.getHistoriesForUser(userId).stream()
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

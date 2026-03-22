package dre.membership.controller;

import dre.membership.dto.payments.PaymentHistoryDTO;
import dre.membership.service.PaymentHistoryService;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/payment-history")
@RequiredArgsConstructor
public class PaymentHistoryController {
    private final PaymentHistoryService paymentHistoryService;

    @GetMapping("/{id}")
    public ResponseEntity<PaymentHistoryDTO> getById(
            @PathVariable @Positive(message = "Payment history ID must be a positive number") Long id) {
        PaymentHistoryDTO paymentHistory = paymentHistoryService.getById(id);
        return ResponseEntity.ok(paymentHistory);
    }

    @GetMapping
    public ResponseEntity<List<PaymentHistoryDTO>> getAll() {
        return ResponseEntity.ok(paymentHistoryService.getAll());
    }
}

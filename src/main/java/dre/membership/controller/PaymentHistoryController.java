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
}

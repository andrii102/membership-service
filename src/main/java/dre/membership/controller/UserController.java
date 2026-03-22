package dre.membership.controller;

import dre.membership.dto.InvoiceDTO;
import dre.membership.dto.UserDTO;
import dre.membership.dto.auth.RegistrationRequest;
import dre.membership.dto.auth.RegistrationResponse;
import dre.membership.dto.payments.PaymentHistoryDTO;
import dre.membership.service.InvoiceService;
import dre.membership.service.PaymentHistoryService;
import dre.membership.service.UserService;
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
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final InvoiceService invoiceService;
    private final PaymentHistoryService paymentHistoryService;

    @PostMapping
    public ResponseEntity<RegistrationResponse> createUser(@Valid @RequestBody RegistrationRequest request) {
        RegistrationResponse responseBody = userService.registerUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseBody);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(
            @PathVariable @Positive(message = "User ID must be a positive number") Long id) {
        UserDTO user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        List<UserDTO> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{userId}/invoices")
    public ResponseEntity<List<InvoiceDTO>> getUserInvoices(
            @PathVariable @Positive(message = "User ID must be a positive number") Long userId) {
        List<InvoiceDTO> invoices = invoiceService.getUserInvoices(userId);
        return ResponseEntity.ok(invoices);
    }

    @GetMapping("/{userId}/payment-history")
    public ResponseEntity<List<PaymentHistoryDTO>> getUserPaymentHistory(
            @PathVariable @Positive(message = "User ID must be a positive number") Long userId) {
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

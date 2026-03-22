package dre.membership.controller;

import dre.membership.dto.PaginatedResponse;
import dre.membership.dto.UserDTO;
import dre.membership.dto.auth.RegistrationRequest;
import dre.membership.dto.auth.RegistrationResponse;
import dre.membership.dto.payments.InvoiceDTO;
import dre.membership.dto.payments.PaymentHistoryDTO;
import dre.membership.service.InvoiceService;
import dre.membership.service.PaymentHistoryService;
import dre.membership.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
    public ResponseEntity<PaginatedResponse<UserDTO>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<UserDTO> userPage = userService.getAllUsers(PageRequest.of(page, size));
        PaginatedResponse<UserDTO> response = PaginatedResponse.<UserDTO>builder()
                .content(userPage.getContent())
                .pageNumber(userPage.getNumber())
                .pageSize(userPage.getSize())
                .totalElements(userPage.getTotalElements())
                .totalPages(userPage.getTotalPages())
                .last(userPage.isLast())
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{userId}/invoices")
    public ResponseEntity<PaginatedResponse<InvoiceDTO>> getUserInvoices(
            @PathVariable @Positive(message = "User ID must be a positive number") Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<InvoiceDTO> invoicePage = invoiceService.getUserInvoices(userId, PageRequest.of(page, size));
        PaginatedResponse<InvoiceDTO> response = PaginatedResponse.<InvoiceDTO>builder()
                .content(invoicePage.getContent())
                .pageNumber(invoicePage.getNumber())
                .pageSize(invoicePage.getSize())
                .totalElements(invoicePage.getTotalElements())
                .totalPages(invoicePage.getTotalPages())
                .last(invoicePage.isLast())
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{userId}/payment-history")
    public ResponseEntity<PaginatedResponse<PaymentHistoryDTO>> getUserPaymentHistory(
            @PathVariable @Positive(message = "User ID must be a positive number") Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<PaymentHistoryDTO> historyPage = paymentHistoryService.getHistoriesForUser(userId, PageRequest.of(page, size));
        PaginatedResponse<PaymentHistoryDTO> response = PaginatedResponse.<PaymentHistoryDTO>builder()
                .content(historyPage.getContent())
                .pageNumber(historyPage.getNumber())
                .pageSize(historyPage.getSize())
                .totalElements(historyPage.getTotalElements())
                .totalPages(historyPage.getTotalPages())
                .last(historyPage.isLast())
                .build();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> updateUser(
            @PathVariable @Positive(message = "User ID must be a positive number") Long id,
            @Valid @RequestBody UserDTO userDTO) {
        UserDTO updatedUser = userService.updateUser(id, userDTO);
        return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(
            @PathVariable @Positive(message = "User ID must be a positive number") Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}

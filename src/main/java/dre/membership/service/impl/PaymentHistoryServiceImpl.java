package dre.membership.service.impl;

import dre.membership.dto.CreatePaymentHistoryDTO;
import dre.membership.dto.payments.PaymentHistoryDTO;
import dre.membership.model.*;
import dre.membership.repository.InMemoryStorage;
import dre.membership.service.PaymentHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class PaymentHistoryServiceImpl implements PaymentHistoryService {
    private final InMemoryStorage storage;

    @Override
    public PaymentHistoryDTO getById(Long id) {
        PaymentHistory paymentHistory = storage.findPaymentHistoryById(id);
        return PaymentHistoryDTO.builder()
                .id(paymentHistory.getId())
                .invoiceId(paymentHistory.getInvoice().getId())
                .userId(paymentHistory.getUser().getId())
                .amountPaid(paymentHistory.getAmountPaid())
                .paymentDate(paymentHistory.getPaymentDate())
                .paymentMethod(paymentHistory.getPaymentMethod())
                .status(paymentHistory.getStatus())
                .build();
    }

    @Override
    public List<PaymentHistoryDTO> getAll() {
        return storage.getAllPaymentHistories().stream()
                .map((paymentHistory) -> PaymentHistoryDTO.builder()
                        .id(paymentHistory.getId())
                        .invoiceId(paymentHistory.getInvoice().getId())
                        .userId(paymentHistory.getUser().getId())
                        .amountPaid(paymentHistory.getAmountPaid())
                        .paymentDate(paymentHistory.getPaymentDate())
                        .paymentMethod(paymentHistory.getPaymentMethod())
                        .status(paymentHistory.getStatus())
                        .build())
                .toList();
    }

    @Override
    public List<PaymentHistory> getHistoriesForInvoice(Long invoiceId) {
        return storage.getAllPaymentHistories().stream()
                .filter(history -> history.getInvoice().getId().equals(invoiceId)).toList();
    }

    @Override
    public List<PaymentHistory> getHistoriesForUser(Long userId) {
        return storage.getAllPaymentHistories().stream()
                .filter(history -> history.getUser().getId().equals(userId))
                .toList();
    }

    @Override
    public PaymentHistoryDTO create(CreatePaymentHistoryDTO request) {
        Invoice invoice = storage.findInvoiceById(request.invoiceId());
        User user = storage.findUserById(request.userId());

        PaymentHistory paymentHistory = PaymentHistory.builder()
                .id(System.currentTimeMillis())
                .invoice(invoice)
                .user(user)
                .amountPaid(request.amountPaid())
                .paymentDate(request.paymentDate())
                .paymentMethod(request.paymentMethod())
                .status(request.status())
                .build();

        storage.addPaymentHistory(paymentHistory);

        return PaymentHistoryDTO.builder()
                .id(paymentHistory.getId())
                .invoiceId(invoice.getId())
                .userId(user.getId())
                .amountPaid(paymentHistory.getAmountPaid())
                .paymentDate(paymentHistory.getPaymentDate())
                .paymentMethod(paymentHistory.getPaymentMethod())
                .status(paymentHistory.getStatus())
                .build();
    }

    public PaymentHistory processPayment(Long invoiceId, BigDecimal amountPaid, PaymentMethod paymentMethod) {
        // Fetch the invoice from storage
        Invoice invoice = storage.findInvoiceById(invoiceId);

        // Validate the invoice state
        if (invoice.getStatus() == InvoiceStatus.PAID) {
            throw new IllegalStateException("This invoice has already been paid.");
        }
        if (invoice.getStatus() == InvoiceStatus.CANCELED) {
            throw new IllegalStateException("Cannot process payment for a cancelled invoice.");
        }

        // Create the payment history record
        PaymentHistory paymentHistory = PaymentHistory.builder()
                .id(System.currentTimeMillis()) // Simulating unique ID generation
                .invoice(invoice)
                .user(invoice.getUser())
                .amountPaid(amountPaid)
                .paymentDate(LocalDateTime.now())
                .paymentMethod(paymentMethod)
                .status(PaymentStatus.PENDING)
                .build();

        // Generate a simple sequential ID (simulating a database auto-increment)
        long nextId = storage.getAllPaymentHistories().size() + 1L;
        paymentHistory.setId(nextId);


        //  Determine payment success (Simulating full payment logic)
        // In a real scenario, you'd check against a payment gateway. Here, we assume
        // success if the amount paid equals or exceeds the invoice total.
        if (amountPaid.compareTo(invoice.getTotalAmount()) >= 0) {
            paymentHistory.setStatus(PaymentStatus.COMPLETED);

            invoice.setStatus(InvoiceStatus.PAID);
            invoice.setPaidDate(LocalDateTime.now());
        } else {
            // Logic for partial payment or failed payment
            paymentHistory.setStatus(PaymentStatus.FAILED);
            // Invoice remains PENDING
        }

        // Save the history record to storage
        storage.addPaymentHistory(paymentHistory);

        return paymentHistory;
    }
}

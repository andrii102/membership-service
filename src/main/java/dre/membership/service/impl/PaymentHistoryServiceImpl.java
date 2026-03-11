package dre.membership.service.impl;

import dre.membership.dto.CreatePaymentHistoryRequest;
import dre.membership.dto.payments.PaymentHistoryDTO;
import dre.membership.model.Invoice;
import dre.membership.model.PaymentHistory;
import dre.membership.model.User;
import dre.membership.repository.InMemoryStorage;
import dre.membership.service.PaymentHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
    public PaymentHistoryDTO create(CreatePaymentHistoryRequest request) {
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
        paymentHistory.setId(System.currentTimeMillis());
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
}

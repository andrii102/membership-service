package dre.membership.service;

import dre.membership.dto.CreatePaymentHistoryDTO;
import dre.membership.dto.payments.PaymentHistoryDTO;
import dre.membership.model.PaymentHistory;

import java.util.List;

public interface PaymentHistoryService {
    PaymentHistoryDTO getById(Long id);
    List<PaymentHistoryDTO> getAll();

    List<PaymentHistory> getHistoriesForInvoice(Long invoiceId);

    List<PaymentHistory> getHistoriesForUser(Long userId);

    PaymentHistoryDTO create(CreatePaymentHistoryDTO createPaymentHistoryRequest);
}

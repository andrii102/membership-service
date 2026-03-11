package dre.membership.service;

import dre.membership.dto.CreatePaymentHistoryRequest;
import dre.membership.dto.payments.PaymentHistoryDTO;
import dre.membership.model.PaymentHistory;
import java.util.List;

public interface PaymentHistoryService {
    PaymentHistoryDTO getById(Long id);
    List<PaymentHistoryDTO> getAll();
    PaymentHistoryDTO create(CreatePaymentHistoryRequest createPaymentHistoryRequest);
}

package dre.membership.dto;

import dre.membership.model.PaymentMethod;
import dre.membership.model.PaymentStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CreatePaymentHistoryRequest(
    Long invoiceId,
    Long userId,
    BigDecimal amountPaid,
    LocalDateTime paymentDate,
    PaymentMethod paymentMethod,
    PaymentStatus status
) {}

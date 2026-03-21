package dre.membership.dto;

import dre.membership.model.InvoiceStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CreateInvoiceRequest(
    Long membershipId,
    Long userId,
    BigDecimal subTotal,
    BigDecimal totalAmount,
    LocalDateTime dueDate,
    InvoiceStatus status,
    LocalDateTime paidDate,
    String description,
    BigDecimal discount
) {}

package dre.membership.model;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentHistory {
    private String id;
    private Invoice invoice;
    private BigDecimal amountPaid;
    private String paymentDate;
}

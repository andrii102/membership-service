package dre.membership.model;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class PaymentHistory {
    private Long id;
    private Invoice invoice;
    private User user;
    private BigDecimal amountPaid;
    private LocalDateTime paymentDate;
    private PaymentMethod paymentMethod;
    private PaymentStatus status;
}

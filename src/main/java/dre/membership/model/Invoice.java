package dre.membership.model;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Invoice {
    private String id;
    private String membershipId;
    private String membershipPlanId;
    private BigDecimal amount;
    private LocalDateTime dueDate;
    private InvoiceStatus status;
}

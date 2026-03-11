package dre.membership.model;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Invoice {
    private Long id;
    private Membership membership; // Direct reference for monolith/collection use
    private MembershipPlan membershipPlan; // Direct reference for monolith/collection use
    private User user; // Direct reference for monolith/collection use
    private BigDecimal amount;
    private LocalDateTime dueDate;
    private InvoiceStatus status;
    private LocalDateTime createdDate; // Track when invoice was created
    private LocalDateTime paidDate; // Track when invoice was paid
    private PaymentMethod paymentMethod; // Enum for payment method
    private String description; // Optional notes or description
    private BigDecimal discount; // Optional discount applied
}

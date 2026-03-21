package dre.membership.model;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class Invoice {
    private Long id;
    private Membership membership;
    private User user;
    private BigDecimal subTotal;
    private BigDecimal discount; // Optional discount applied
    private BigDecimal totalAmount; // subTotal - discount
    private LocalDateTime dueDate;
    private InvoiceStatus status;
    private LocalDateTime createdDate;
    private LocalDateTime paidDate;
    private String description; // Optional notes or description
}

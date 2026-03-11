package dre.membership.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class Membership {
    private Long id;
    private User user; // Direct reference for monolith/collection use
    private MembershipPlan plan; // Direct reference for monolith/collection use
    private MembershipStatus status;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private boolean autoRenew;
    private String cancellationReason; // Optional: reason for cancellation
}

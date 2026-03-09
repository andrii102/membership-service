package dre.membership.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class Membership {
    private String id;
    private User user;
    private MembershipPlan plan;
    private MembershipStatus status;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private boolean autoRenew;
}

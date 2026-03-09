package dre.membership.dto.membership;

import dre.membership.model.MembershipStatus;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public class MembershipDTO {
    private String id;
    private String userId;
    private String planId;
    private MembershipStatus status;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private boolean autoRenew;
}

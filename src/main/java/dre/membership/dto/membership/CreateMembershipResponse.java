package dre.membership.dto.membership;

import dre.membership.model.MembershipStatus;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record CreateMembershipResponse(
        String id,
        String userId,
        String membershipPlanId,
        MembershipStatus status,
        LocalDateTime startDate,
        LocalDateTime endDate,
        boolean autoRenew
) {
}

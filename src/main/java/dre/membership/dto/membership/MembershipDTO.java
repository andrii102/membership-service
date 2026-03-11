package dre.membership.dto.membership;

import dre.membership.model.MembershipStatus;
import dre.membership.model.User;
import dre.membership.model.MembershipPlan;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record MembershipDTO(
        Long id,
        User user,
        MembershipPlan plan,
        MembershipStatus status,
        LocalDateTime startDate,
        LocalDateTime endDate,
        boolean autoRenew
) { }

package dre.membership.dto.membership;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record MembershipPlanDTO (
        String id,
        String name,
        String description,
        BigDecimal price,
        int billingCycleDays
)
{ }

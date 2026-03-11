package dre.membership.dto.membership;

import java.math.BigDecimal;

public record CreateMembershipPlanRequest (
        String name,
        String description,
        BigDecimal price,
        int billingCycleDays,
        String perks
)
{}

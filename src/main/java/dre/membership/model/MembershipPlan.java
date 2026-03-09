package dre.membership.model;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class MembershipPlan {
    private String id;
    private String name;
    private String description;
    private BigDecimal price;
    private int billingCycleDays;
}

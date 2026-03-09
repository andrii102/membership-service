package dre.membership.service;

import dre.membership.dto.membership.CreateMembershipPlanRequest;
import dre.membership.dto.membership.MembershipPlanDTO;

import java.util.List;

public interface MembershipPlanService {
    MembershipPlanDTO createMembershipPlan(CreateMembershipPlanRequest request);

    MembershipPlanDTO getMembershipPlanById(String id);

    List<MembershipPlanDTO> getAllMembershipPlans();
}

package dre.membership.service;

import dre.membership.dto.membership.CreateMembershipResponse;
import dre.membership.dto.membership.MembershipDTO;

public interface MembershipService {
        CreateMembershipResponse createMembership(String userId, String planId);
        MembershipDTO getMembershipById(String membershipId);
        void cancelMembership(String membershipId);
        void updateMembershipPlan(String membershipId, String newPlanId);
        String getMembershipStatus(String membershipId);
}

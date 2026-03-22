package dre.membership.service;

import dre.membership.dto.membership.CreateMembershipResponse;
import dre.membership.dto.membership.MembershipDTO;

public interface MembershipService {
        CreateMembershipResponse createMembership(Long userId, Long planId);
        MembershipDTO getMembershipById(Long membershipId);
        void cancelMembership(Long membershipId);
        MembershipDTO changeMembershipPlan(Long membershipId, Long newPlanId);
        String getMembershipStatus(Long membershipId);
        void deleteMembership(Long membershipId);
}

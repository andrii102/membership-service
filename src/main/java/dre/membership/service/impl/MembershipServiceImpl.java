package dre.membership.service.impl;

import dre.membership.dto.membership.CreateMembershipResponse;
import dre.membership.dto.membership.MembershipDTO;
import dre.membership.model.Membership;
import dre.membership.model.MembershipPlan;
import dre.membership.model.MembershipStatus;
import dre.membership.model.User;
import dre.membership.repository.InMemoryStorage;
import dre.membership.service.MembershipService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class MembershipServiceImpl implements MembershipService {

    private final InMemoryStorage storage;

    @Override
    public CreateMembershipResponse createMembership(String userId, String planId) {
        User user = storage.findUserById(userId);
        MembershipPlan plan = storage.findPlanById(planId);

        Membership membership = Membership.builder()
                .id(UUID.randomUUID().toString())
                .user(user)
                .plan(plan)
                .status(MembershipStatus.ACTIVE)
                .startDate(LocalDateTime.now())
                .endDate(LocalDateTime.now().plusDays(plan.getBillingCycleDays()))
                .autoRenew(true)
                .build();

        storage.addMembership(membership);

        return CreateMembershipResponse.builder()
                .id(membership.getId())
                .userId(membership.getUser().getId())
                .membershipPlanId(membership.getPlan().getId())
                .status(membership.getStatus())
                .startDate(membership.getStartDate())
                .endDate(membership.getEndDate())
                .autoRenew(membership.isAutoRenew())
                .build();
    }

    @Override
    public MembershipDTO getMembershipById(String membershipId) {
        Membership membership = storage.findMembershipById(membershipId);

        return MembershipDTO.builder()
                .id(membership.getId())
                .userId(membership.getUser().getId())
                .planId(membership.getPlan().getId())
                .status(membership.getStatus())
                .startDate(membership.getStartDate())
                .endDate(membership.getEndDate())
                .autoRenew(membership.isAutoRenew())
                .build();
    }

    @Override
    public void cancelMembership(String membershipId) {
        Membership membership = storage.findMembershipById(membershipId);
        membership.setStatus(MembershipStatus.CANCELED);
        membership.setEndDate(LocalDateTime.now());
    }

    @Override
    public void updateMembershipPlan(String membershipId, String newPlanId) {
        Membership membership = storage.findMembershipById(membershipId);
        MembershipPlan newPlan = storage.findPlanById(newPlanId);
        membership.setPlan(newPlan);
    }

    @Override
    public String getMembershipStatus(String membershipId) {
        return storage.findMembershipById(membershipId).getStatus().name();
    }
}

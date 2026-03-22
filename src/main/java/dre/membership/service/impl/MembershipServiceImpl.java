package dre.membership.service.impl;

import dre.membership.dto.membership.CreateMembershipResponse;
import dre.membership.dto.membership.MembershipDTO;
import dre.membership.exception.EntityNotFound;
import dre.membership.model.Membership;
import dre.membership.model.MembershipPlan;
import dre.membership.model.MembershipStatus;
import dre.membership.model.User;
import dre.membership.repository.MembershipPlanRepository;
import dre.membership.repository.MembershipRepository;
import dre.membership.repository.UserRepository;
import dre.membership.service.MembershipService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class MembershipServiceImpl implements MembershipService {

    private final MembershipRepository membershipRepository;
    private final UserRepository userRepository;
    private final MembershipPlanRepository planRepository;

    @Override
    public CreateMembershipResponse createMembership(Long userId, Long planId) {
        log.info("Creating membership for user ID: {} with plan ID: {}", userId, planId);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFound("User not found"));

        MembershipPlan plan = planRepository.findById(planId)
                .orElseThrow(() -> new EntityNotFound("Membership plan not found"));

        Membership membership = Membership.builder()
                .user(user)
                .plan(plan)
                .status(MembershipStatus.ACTIVE)
                .startDate(LocalDateTime.now())
                .endDate(LocalDateTime.now().plusDays(plan.getBillingCycleDays()))
                .autoRenew(true)
                .build();

        Membership savedMembership = membershipRepository.save(membership);
        log.info("Membership created successfully with ID: {}", savedMembership.getId());

        return CreateMembershipResponse.builder()
                .id(savedMembership.getId())
                .userId(savedMembership.getUser().getId())
                .membershipPlanId(savedMembership.getPlan().getId())
                .status(savedMembership.getStatus())
                .startDate(savedMembership.getStartDate())
                .endDate(savedMembership.getEndDate())
                .autoRenew(savedMembership.isAutoRenew())
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public MembershipDTO getMembershipById(Long membershipId) {
        log.info("Retrieving membership with ID: {}", membershipId);
        Membership membership = membershipRepository.findById(membershipId)
                .orElseThrow(() -> {
                    log.warn("Membership not found with ID: {}", membershipId);
                    return new EntityNotFound("Membership not found");
                });

        return mapToDTO(membership);
    }

    @Override
    public void cancelMembership(Long membershipId) {
        log.info("Cancelling membership with ID: {}", membershipId);
        Membership membership = membershipRepository.findById(membershipId)
                .orElseThrow(() -> new EntityNotFound("Membership not found"));

        membership.setStatus(MembershipStatus.CANCELED);
        membership.setEndDate(LocalDateTime.now());
        membershipRepository.save(membership);
        log.info("Membership cancelled successfully");
    }

    @Override
    @Transactional(readOnly = true)
    public String getMembershipStatus(Long membershipId) {
        Membership membership = membershipRepository.findById(membershipId)
                .orElseThrow(() -> new EntityNotFound("Membership not found"));
        return membership.getStatus().name();
    }

    @Override
    public MembershipDTO changeMembershipPlan(Long membershipId, Long newPlanId) {
        log.info("Updating membership {} with new plan {}", membershipId, newPlanId);
        Membership membership = membershipRepository.findById(membershipId)
                .orElseThrow(() -> new EntityNotFound("Membership not found"));

        MembershipPlan newPlan = planRepository.findById(newPlanId)
                .orElseThrow(() -> new EntityNotFound("Membership plan not found"));

        membership.setPlan(newPlan);
        Membership updatedMembership = membershipRepository.save(membership);
        log.info("Membership plan updated successfully");
        return mapToDTO(updatedMembership);
    }

    @Override
    public void deleteMembership(Long membershipId) {
        log.info("Deleting membership with ID: {}", membershipId);
        if (!membershipRepository.existsById(membershipId)) {
            log.warn("Membership not found with ID: {}", membershipId);
            throw new EntityNotFound("Membership not found");
        }
        membershipRepository.deleteById(membershipId);
        log.info("Membership deleted successfully with ID: {}", membershipId);
    }

    private MembershipDTO mapToDTO(Membership membership) {
        return MembershipDTO.builder()
                .id(membership.getId())
                .userId(membership.getUser().getId())
                .membershipPlanId(membership.getPlan().getId())
                .status(membership.getStatus())
                .startDate(membership.getStartDate())
                .endDate(membership.getEndDate())
                .autoRenew(membership.isAutoRenew())
                .build();
    }
}

package dre.membership.service.impl;

import dre.membership.dto.membership.CreateMembershipPlanRequest;
import dre.membership.dto.membership.MembershipPlanDTO;
import dre.membership.exception.EntityNotFound;
import dre.membership.model.MembershipPlan;
import dre.membership.repository.MembershipPlanRepository;
import dre.membership.service.MembershipPlanService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class MembershipPlanServiceImpl implements MembershipPlanService {

    private final MembershipPlanRepository planRepository;

    @Override
    public MembershipPlanDTO createMembershipPlan(CreateMembershipPlanRequest request) {
        log.info("Creating new membership plan: {}", request.name());

        if (planRepository.existsByName(request.name())) {
            throw new IllegalArgumentException("Membership plan with this name already exists");
        }

        MembershipPlan plan = MembershipPlan.builder()
                .name(request.name())
                .description(request.description())
                .price(request.price())
                .billingCycleDays(request.billingCycleDays())
                .perks(request.perks())
                .build();

        MembershipPlan savedPlan = planRepository.save(plan);
        log.info("Membership plan created successfully with ID: {}", savedPlan.getId());

        return mapToDTO(savedPlan);
    }

    @Override
    @Transactional(readOnly = true)
    public MembershipPlanDTO getMembershipPlanById(Long id) {
        log.info("Retrieving membership plan with id: {}", id);
        MembershipPlan plan = planRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Membership plan not found with ID: {}", id);
                    return new EntityNotFound("Membership plan not found");
                });
        return mapToDTO(plan);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MembershipPlanDTO> getAllMembershipPlans() {
        log.info("Retrieving all membership plans");
        return planRepository.findAll().stream()
                .map(this::mapToDTO)
                .toList();
    }

    private MembershipPlanDTO mapToDTO(MembershipPlan plan) {
        return MembershipPlanDTO.builder()
                .id(plan.getId())
                .name(plan.getName())
                .description(plan.getDescription())
                .price(plan.getPrice())
                .billingCycleDays(plan.getBillingCycleDays())
                .perks(plan.getPerks())
                .build();
    }
}

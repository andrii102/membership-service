package dre.membership.service.impl;

import dre.membership.dto.membership.CreateMembershipPlanRequest;
import dre.membership.dto.membership.MembershipPlanDTO;
import dre.membership.model.MembershipPlan;
import dre.membership.repository.InMemoryStorage;
import dre.membership.service.MembershipPlanService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class MembershipPlanServiceImpl implements MembershipPlanService {

    private final InMemoryStorage storage;

    @Override
    public MembershipPlanDTO createMembershipPlan(CreateMembershipPlanRequest request) {
        log.info("Creating new membership plan");
        MembershipPlan plan = MembershipPlan.builder()
                .id(UUID.randomUUID().toString())
                .name(request.name())
                .description(request.description())
                .price(request.price())
                .billingCycleDays(request.billingCycleDays())
                .build();
        storage.addPlan(plan);

        return MembershipPlanDTO.builder()
                .id(plan.getId())
                .name(plan.getName())
                .description(plan.getDescription())
                .price(plan.getPrice())
                .billingCycleDays(plan.getBillingCycleDays())
                .build();
    }

    @Override
    public MembershipPlanDTO getMembershipPlanById(String id) {
        log.info("Retrieving membership plan with id: {}", id);
        MembershipPlan plan = storage.findPlanById(id);
        return MembershipPlanDTO.builder()
                .id(plan.getId())
                .name(plan.getName())
                .description(plan.getDescription())
                .price(plan.getPrice())
                .billingCycleDays(plan.getBillingCycleDays())
                .build();
    }

    @Override
    public List<MembershipPlanDTO> getAllMembershipPlans() {
        log.info("Retrieving all membership plans");
        return storage.getPlans().stream()
                .map(plan -> MembershipPlanDTO.builder()
                        .id(plan.getId())
                        .name(plan.getName())
                        .description(plan.getDescription())
                        .price(plan.getPrice())
                        .billingCycleDays(plan.getBillingCycleDays())
                        .build())
                .toList();
    }
}

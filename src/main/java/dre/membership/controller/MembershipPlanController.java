package dre.membership.controller;

import dre.membership.dto.membership.CreateMembershipPlanRequest;
import dre.membership.dto.membership.MembershipPlanDTO;
import dre.membership.service.MembershipPlanService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/membership-plans")
@RequiredArgsConstructor
public class MembershipPlanController {

    private final MembershipPlanService membershipPlanService;

    @PostMapping
    public ResponseEntity<MembershipPlanDTO> createMembershipPlan(@Valid @RequestBody CreateMembershipPlanRequest request) {
        MembershipPlanDTO responseBody = membershipPlanService.createMembershipPlan(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseBody);
    }

    @GetMapping
    public ResponseEntity<List<MembershipPlanDTO>> getAllMembershipPlans() {
        List<MembershipPlanDTO> plans = membershipPlanService.getAllMembershipPlans();
        return ResponseEntity.ok(plans);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MembershipPlanDTO> getMembershipPlanById(
            @PathVariable @Positive(message = "Membership plan ID must be a positive number") Long id) {
        MembershipPlanDTO responseBody = membershipPlanService.getMembershipPlanById(id);
        return ResponseEntity.ok(responseBody);
    }
}

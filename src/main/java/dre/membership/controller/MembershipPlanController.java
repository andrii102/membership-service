package dre.membership.controller;

import dre.membership.dto.membership.CreateMembershipPlanRequest;
import dre.membership.dto.membership.MembershipPlanDTO;
import dre.membership.exception.EntityNotFound;
import dre.membership.service.MembershipPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/memberships/plans")
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class MembershipPlanController {

    private final MembershipPlanService membershipPlanService;

    @PostMapping
    public ResponseEntity<MembershipPlanDTO> createMembershipPlan(@RequestBody CreateMembershipPlanRequest request) {
        MembershipPlanDTO responseBody = membershipPlanService.createMembershipPlan(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseBody);
    }

    @GetMapping
    public ResponseEntity<List<MembershipPlanDTO>> getAllMembershipPlans() {
        List<MembershipPlanDTO> plans = membershipPlanService.getAllMembershipPlans();
        return ResponseEntity.ok(plans);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MembershipPlanDTO> getMembershipPlanById(@PathVariable String id) {
        MembershipPlanDTO responseBody;
        try {
            responseBody = membershipPlanService.getMembershipPlanById(id);
        } catch (EntityNotFound e) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(responseBody);
    }
}

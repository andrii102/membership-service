package dre.membership.controller;

import dre.membership.dto.membership.CreateMembershipRequest;
import dre.membership.dto.membership.CreateMembershipResponse;
import dre.membership.dto.membership.MembershipDTO;
import dre.membership.service.MembershipService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

@RestController
@RequestMapping("/memberships")
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class MembershipController {

    private final MembershipService membershipService;

    @PostMapping
    public ResponseEntity<CreateMembershipResponse> createMembership(@Valid @RequestBody CreateMembershipRequest request) {
        CreateMembershipResponse responseBody = membershipService.createMembership(request.userId(), request.planId());
        return ResponseEntity.status(HttpStatus.CREATED).body(responseBody);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MembershipDTO> getMembershipById(
            @PathVariable @Positive(message = "Membership ID must be a positive number") Long id) {
        MembershipDTO membership = membershipService.getMembershipById(id);
        return ResponseEntity.ok(membership);
    }

}

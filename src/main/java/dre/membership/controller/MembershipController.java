package dre.membership.controller;

import dre.membership.dto.membership.CreateMembershipRequest;
import dre.membership.dto.membership.CreateMembershipResponse;
import dre.membership.dto.membership.MembershipDTO;
import dre.membership.service.MembershipService;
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

@RestController
@RequestMapping("/memberships")
@RequiredArgsConstructor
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

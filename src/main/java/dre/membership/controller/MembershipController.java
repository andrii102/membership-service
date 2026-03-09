package dre.membership.controller;

import dre.membership.dto.membership.CreateMembershipResponse;
import dre.membership.dto.membership.MembershipDTO;
import dre.membership.exception.EntityNotFound;
import dre.membership.service.MembershipService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/membership")
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class MembershipController {

    private final MembershipService membershipService;

    @PostMapping
    public ResponseEntity<CreateMembershipResponse> createMembership(String userId, String planId) {
        CreateMembershipResponse responseBody = membershipService.createMembership(userId, planId);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseBody);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MembershipDTO> getMembershipById(@PathVariable String id) {
        MembershipDTO membership;
        try {
             membership = membershipService.getMembershipById(id);
        } catch (EntityNotFound e) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(membership);
    }

}

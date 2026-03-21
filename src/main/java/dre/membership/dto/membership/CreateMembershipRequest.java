package dre.membership.dto.membership;

public record CreateMembershipRequest(
        Long userId,
        Long planId
) {
}

package dre.membership.dto.auth;

public record LoginRequest(
        String identifier,
        String password
) {
}

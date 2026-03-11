package dre.membership.dto.auth;

public record RegistrationRequest(
        String username,
        String email,
        String password,
        String firstName,
        String lastName,
        String phoneNumber,
        String accessCardId,
        String address,
        String status
) {
}

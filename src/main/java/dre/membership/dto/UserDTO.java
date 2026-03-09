package dre.membership.dto;

import dre.membership.model.UserRole;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record UserDTO(
        String id,
        String username,
        String email,
        String firstName,
        String lastName,
        String phoneNumber,
        String accessCardId,
        UserRole role,
        boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}

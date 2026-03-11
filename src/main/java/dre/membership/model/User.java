package dre.membership.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class User {
    private Long id;
    private String username;
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String accessCardId;
    private UserRole role;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String address; // Optional
    private UserStatus status;
}

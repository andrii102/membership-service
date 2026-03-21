package dre.membership.service.impl;

import dre.membership.dto.UserDTO;
import dre.membership.dto.auth.LoginRequest;
import dre.membership.dto.auth.RegistrationResponse;
import dre.membership.dto.auth.RegistrationRequest;
import dre.membership.exception.EntityNotFound;
import dre.membership.model.User;
import dre.membership.model.UserRole;
import dre.membership.model.UserStatus;
import dre.membership.repository.InMemoryStorage;
import dre.membership.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class UserServiceImpl implements UserService {

    private final InMemoryStorage storage;

    @Override
    public RegistrationResponse registerUser(RegistrationRequest request) {
        log.info("Registering new user");

        User user = User.builder()
                .id(System.currentTimeMillis())
                .username(request.username())
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .password(hashPassword(request.password()))
                .phoneNumber(request.phoneNumber())
                .accessCardId(request.accessCardId())
                .role(UserRole.MEMBER)
                .createdAt(LocalDateTime.now())
                .updatedAt(null)
                .address(request.address())
                .status(UserStatus.ACTIVE)
                .build();

        storage.addUser(user);
        log.info("User registered successfully with ID: {}", user.getId());

        return RegistrationResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .username(user.getUsername())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .phoneNumber(user.getPhoneNumber())
                .accessCardId(user.getAccessCardId())
                .role(user.getRole())
                .build();
    }

    private String hashPassword(String password) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (java.security.NoSuchAlgorithmException e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }

    @Override
    public String authenticateUser(LoginRequest request) {
        log.info("Authenticating user with identifier: {}", request.identifier());

        try {
            User user = findUserByIdentifier(request.identifier());

            if (user.getStatus() != UserStatus.ACTIVE) {
                log.warn("Authentication failed: User is not active");
                return null;
            }

            String hashedPassword = hashPassword(request.password());
            if (user.getPassword().equals(hashedPassword)) {
                log.info("User authenticated successfully");
                return user.getId().toString(); // Convert Long to String for authentication
            } else {
                log.warn("Authentication failed: Invalid password");
                return null;
            }
        } catch (Exception e) {
            log.warn("Authentication failed: User not found");
            return null;
        }
    }

    private User findUserByIdentifier(String identifier) {
        if (identifier.contains("@")) {
            return storage.findUserByEmail(identifier);
        } else if (identifier.matches("//d+")) {
            return storage.findUserByPhoneNumber(identifier);
        } else {
            return storage.findUserByUsername(identifier);
        }
    }

    @Override
    public UserDTO getUserById(Long id) {
        try {
            User user = storage.findUserById(id);
            return UserDTO.builder()
                    .id(user.getId())
                    .username(user.getUsername())
                    .firstName(user.getFirstName())
                    .lastName(user.getLastName())
                    .email(user.getEmail())
                    .phoneNumber(user.getPhoneNumber())
                    .accessCardId(user.getAccessCardId())
                    .role(user.getRole())
                    .createdAt(user.getCreatedAt())
                    .updatedAt(user.getUpdatedAt())
                    .address(user.getAddress())
                    .status(user.getStatus())
                    .build();
        } catch (EntityNotFound e) {
            log.warn("User not found with ID: {}", id);
            throw new EntityNotFound("User not found");
        }
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return storage.getUsers().stream()
                .map(user -> UserDTO.builder()
                        .id(user.getId())
                        .username(user.getUsername())
                        .firstName(user.getFirstName())
                        .lastName(user.getLastName())
                        .email(user.getEmail())
                        .phoneNumber(user.getPhoneNumber())
                        .accessCardId(user.getAccessCardId())
                        .role(user.getRole())
                        .createdAt(user.getCreatedAt())
                        .updatedAt(user.getUpdatedAt())
                        .address(user.getAddress())
                        .status(user.getStatus())
                        .build())
                .toList();
    }
}

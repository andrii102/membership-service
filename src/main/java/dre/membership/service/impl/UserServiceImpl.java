package dre.membership.service.impl;

import dre.membership.dto.UserDTO;
import dre.membership.dto.auth.LoginRequest;
import dre.membership.dto.auth.RegistrationRequest;
import dre.membership.dto.auth.RegistrationResponse;
import dre.membership.exception.EntityNotFound;
import dre.membership.model.User;
import dre.membership.model.UserRole;
import dre.membership.model.UserStatus;
import dre.membership.repository.UserRepository;
import dre.membership.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public RegistrationResponse registerUser(RegistrationRequest request) {
        log.info("Registering new user with username: {}", request.username());

        if (userRepository.existsByUsername(request.username())) {
            throw new IllegalArgumentException("Username already exists");
        }
        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email already exists");
        }

        User user = User.builder()
                .username(request.username())
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .password(hashPassword(request.password()))
                .phoneNumber(request.phoneNumber())
                .accessCardId(request.accessCardId())
                .role(UserRole.MEMBER)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .address(request.address())
                .status(UserStatus.ACTIVE)
                .build();

        User savedUser = userRepository.save(user);
        log.info("User registered successfully with ID: {}", savedUser.getId());

        return RegistrationResponse.builder()
                .id(savedUser.getId())
                .email(savedUser.getEmail())
                .username(savedUser.getUsername())
                .firstName(savedUser.getFirstName())
                .lastName(savedUser.getLastName())
                .phoneNumber(savedUser.getPhoneNumber())
                .accessCardId(savedUser.getAccessCardId())
                .role(savedUser.getRole())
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
            return userRepository.findByEmail(identifier)
                    .orElseThrow(() -> new EntityNotFound("User not found"));
        } else if (identifier.matches("\\d+")) {
            return userRepository.findByPhoneNumber(identifier)
                    .orElseThrow(() -> new EntityNotFound("User not found"));
        } else {
            return userRepository.findByUsername(identifier)
                    .orElseThrow(() -> new EntityNotFound("User not found"));
        }
    }

    @Override
    @Transactional(readOnly = true)
    public UserDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("User not found with ID: {}", id);
                    return new EntityNotFound("User not found");
                });
        return mapToDTO(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::mapToDTO)
                .toList();
    }

    private UserDTO mapToDTO(User user) {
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
    }
}

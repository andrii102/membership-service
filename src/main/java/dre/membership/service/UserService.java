package dre.membership.service;

import dre.membership.dto.auth.LoginRequest;
import dre.membership.dto.UserDTO;
import dre.membership.dto.auth.RegistrationResponse;
import dre.membership.dto.auth.RegistrationRequest;

import java.util.List;

public interface UserService {
    RegistrationResponse registerUser(RegistrationRequest request);

    String authenticateUser(LoginRequest request);

    UserDTO getUserById(String id);

    List<UserDTO> getAllUsers();
}

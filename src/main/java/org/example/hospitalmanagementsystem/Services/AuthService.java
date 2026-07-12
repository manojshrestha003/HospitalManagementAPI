package org.example.hospitalmanagementsystem.Services;

import lombok.RequiredArgsConstructor;
import org.example.hospitalmanagementsystem.Repositories.UserRepository;
import org.example.hospitalmanagementsystem.dto.*;
import org.example.hospitalmanagementsystem.entities.Role;
import org.example.hospitalmanagementsystem.entities.User;
import org.example.hospitalmanagementsystem.Security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    private static final Set<Role> SELF_ASSIGNABLE_ROLES = Set.of(Role.PATIENT, Role.RECEPTIONIST, Role.DOCTOR);

    // Register
    public RegisterResponse register(RegisterRequest request) {

        if (userRepository.existsByUsername(request.username())) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepository.existsByEmail(request.email())) {
            throw new RuntimeException("Email already exists");
        }

        Role assignedRole = request.role();

        if (!SELF_ASSIGNABLE_ROLES.contains(assignedRole)) {
            throw new RuntimeException("You can only register as PATIENT, RECEPTIONIST, or DOCTOR");
        }

        User user = User.builder()
                .username(request.username())
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .role(assignedRole)
                .enabled(true)
                .build();

        userRepository.save(user);

        UserResponse userResponse = toUserResponse(user);

        return new RegisterResponse(true, "User registered successfully", userResponse);
    }

    // Login
    public LoginResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.username(),
                        request.password()
                )
        );

        User user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtService.generateToken(buildUserDetails(user));

        UserResponse userResponse = toUserResponse(user);

        return new LoginResponse(true, userResponse, token);
    }

    private UserResponse toUserResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                user.isEnabled()
        );
    }

    private UserDetails buildUserDetails(User user) {
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                user.isEnabled(),
                true, true, true,
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))
        );
    }
}

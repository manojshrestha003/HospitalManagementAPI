package org.example.hospitalmanagementsystem.dto;

import org.example.hospitalmanagementsystem.entities.Role;

public record UserResponse(Long id, String username, String email, Role role, boolean enabled) {
}

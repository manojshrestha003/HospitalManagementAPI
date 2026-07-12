package org.example.hospitalmanagementsystem.dto;

public record LoginResponse(boolean success, UserResponse user, String token) {
}

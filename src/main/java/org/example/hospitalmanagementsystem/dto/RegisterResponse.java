package org.example.hospitalmanagementsystem.dto;

public record RegisterResponse(boolean success, String message, UserResponse user) {
}

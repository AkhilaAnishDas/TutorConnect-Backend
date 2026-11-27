package com.tutorconnect.dto;
import jakarta.validation.constraints.*;
public class AuthDtos {
 public record RegisterRequest(@NotBlank String name,@Email @NotBlank String email,@Size(min=8) String password,String role) {}
 public record LoginRequest(@Email @NotBlank String email,@NotBlank String password) {}
 public record AuthResponse(String token,Long id,String name,String email,String role) {}
}

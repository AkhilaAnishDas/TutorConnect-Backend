package com.tutorconnect.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
public class Requests {
 public record TutorProfileRequest(@Size(max=2000) String bio,String qualification,@Min(0) Integer experienceYears,@DecimalMin("0.0") BigDecimal hourlyRate,String mode) {}
 public record SubjectRequest(@NotBlank String name,String description) {}
 public record BookingRequest(@NotNull Long tutorId,@NotNull Long subjectId,@NotNull LocalDateTime startAt,@NotNull LocalDateTime endAt,String notes) {}
 public record StatusRequest(@NotNull String status) {}
 public record ReviewRequest(@NotNull Long bookingId,@Min(1) @Max(5) Integer rating,String comment) {}
}

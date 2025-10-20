package se.sit.EE_Lection_4_Uppgift.message.dto;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public record MessageCreationDTO(
        @NotBlank
        String message,
        boolean pinned
) {
}

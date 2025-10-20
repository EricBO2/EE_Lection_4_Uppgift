package se.sit.EE_Lection_4_Uppgift.message.dto;

import java.time.LocalDateTime;

public record MessageResponseDTO (
        String message,
        LocalDateTime createdAt,
        boolean pinned
){
}

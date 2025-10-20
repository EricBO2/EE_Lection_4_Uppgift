package se.sit.EE_Lection_4_Uppgift.message;


import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("message")
public record Message(

        Long id,
        String message,
        LocalDateTime createdAt,
        boolean pinned
) {
}

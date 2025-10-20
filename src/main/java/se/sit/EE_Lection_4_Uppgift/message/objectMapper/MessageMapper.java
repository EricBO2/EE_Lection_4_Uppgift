package se.sit.EE_Lection_4_Uppgift.message.objectMapper;

import jakarta.validation.constraints.Null;
import org.springframework.stereotype.Component;
import se.sit.EE_Lection_4_Uppgift.message.Message;
import se.sit.EE_Lection_4_Uppgift.message.dto.MessageCreationDTO;
import se.sit.EE_Lection_4_Uppgift.message.dto.MessageResponseDTO;

import java.time.LocalDateTime;

@Component
public class MessageMapper {

    public Message toEntity(MessageCreationDTO message) {
        return new Message(
                null,
                message.message(),
                LocalDateTime.now(),
                message.pinned()
        );
    }

    public MessageResponseDTO toDTO(Message message) {
        return new MessageResponseDTO(
                message.message(),
                message.createdAt(),
                message.pinned()
        );
    }
}

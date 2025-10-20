package se.sit.EE_Lection_4_Uppgift.message;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import se.sit.EE_Lection_4_Uppgift.message.dto.MessageCreationDTO;
import se.sit.EE_Lection_4_Uppgift.message.dto.MessageResponseDTO;
import se.sit.EE_Lection_4_Uppgift.message.objectMapper.MessageMapper;

@Service
public class MessageService {
    private final MessageRepository messageRepository;
    private final MessageMapper messageMapper;
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    public MessageService(MessageRepository messageRepository, MessageMapper messageMapper) {
        this.messageRepository = messageRepository;
        this.messageMapper = messageMapper;
    }

    public Mono<MessageResponseDTO> createMessage(MessageCreationDTO message) {

        logger.info("Creating message {}", message);

        return messageRepository.save(messageMapper.toEntity(message)).map(messageMapper::toDTO);
    }
}

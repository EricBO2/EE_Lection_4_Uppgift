package se.sit.EE_Lection_4_Uppgift.message;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import se.sit.EE_Lection_4_Uppgift.message.dto.MessageCreationDTO;
import se.sit.EE_Lection_4_Uppgift.message.dto.MessageResponseDTO;

@RestController
public class MessageController {

    private final MessageService messageService;

    @Autowired
    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }


    @PostMapping
    public Mono<ResponseEntity<MessageResponseDTO>> sendMessage(@Valid @RequestBody MessageCreationDTO message) {
        return messageService.createMessage(message)
                .map(message1 ->
                        ResponseEntity.status(HttpStatus.CREATED).body(message1));

    }
}

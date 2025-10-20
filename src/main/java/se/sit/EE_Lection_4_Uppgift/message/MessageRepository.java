package se.sit.EE_Lection_4_Uppgift.message;

import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface MessageRepository extends R2dbcRepository<Message, Long> {

}

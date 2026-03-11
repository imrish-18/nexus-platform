package com.nexus.user.messaging;


import com.nexus.user.domain.port.in.CreateProfileUseCase;
import com.nexus.user.event.UserRegisteredEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class UserRegistrationListener {


    private final CreateProfileUseCase createProfileUseCase;

    @KafkaListener(
            topics = "identity.user.registered.v1",
            groupId = "user-service-group"
    )
    public void consume(UserRegisteredEvent event) {

        log.info("Received user registered event {}", event);

        createProfileUseCase.create(
                event.getUserId(),
                event.getEmail()
        );
    }
}

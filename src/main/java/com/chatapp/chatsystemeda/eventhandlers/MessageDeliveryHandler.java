package com.chatapp.chatsystemeda.eventhandlers;

import com.chatapp.chatsystemeda.events.MessageDeliveredEvent;
import com.chatapp.chatsystemeda.events.MessageSentEvent;
import com.chatapp.chatsystemeda.infrastructure.kafka.EventPublisher;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;

@Component
public class MessageDeliveryHandler {

    private final SimpMessagingTemplate messagingTemplate;
    private final EventPublisher eventPublisher;

    public MessageDeliveryHandler(SimpMessagingTemplate messagingTemplate,
                                  EventPublisher eventPublisher) {
        this.messagingTemplate = messagingTemplate;
        this.eventPublisher = eventPublisher;
    }


    public void onMessageSent(MessageSentEvent event) {

        // Broadcast to all subscribers of the room
        messagingTemplate.convertAndSend(
                "/topic/rooms/" + event.getRoomId(),
                event
        );

        // Publish MessageDeliveredEvent
        MessageDeliveredEvent deliveredEvent = new MessageDeliveredEvent(
                event.getMessageId(),
                event.getRoomId(),
                List.of("demoUser"), // placeholder for actual presence logic
                Instant.now()
        );

        eventPublisher.publish(deliveredEvent);
    }
}

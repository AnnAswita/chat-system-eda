package com.chatapp.chatsystemeda.infrastructure.kafka;

import com.chatapp.chatsystemeda.events.*;
import com.chatapp.chatsystemeda.eventhandlers.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EventSubscriber {

    private final ObjectMapper objectMapper = new ObjectMapper();

    private final MessageDeliveryHandler messageDeliveryHandler;
    private final PresenceHandler presenceHandler;
    private final LoggingHandler loggingHandler;
    private final HistoryPersistenceHandler historyPersistenceHandler;

    public EventSubscriber(MessageDeliveryHandler messageDeliveryHandler,
                           PresenceHandler presenceHandler,
                           LoggingHandler loggingHandler,
                           HistoryPersistenceHandler historyPersistenceHandler) {
        this.messageDeliveryHandler = messageDeliveryHandler;
        this.presenceHandler = presenceHandler;
        this.loggingHandler = loggingHandler;
        this.historyPersistenceHandler = historyPersistenceHandler;
    }

    // -----------------------------
    // MessageSentEvent
    // -----------------------------
    @KafkaListener(topics = "MessageSentEvent", groupId = "chat-consumers")
    public void onMessageSent(String payload) throws Exception {
        MessageSentEvent event = objectMapper.readValue(payload, MessageSentEvent.class);
        loggingHandler.onAnyEvent(payload);
        messageDeliveryHandler.onMessageSent(event);
    }

    // -----------------------------
    // MessageDeliveredEvent
    // -----------------------------
    @KafkaListener(topics = "MessageDeliveredEvent", groupId = "chat-consumers")
    public void onMessageDelivered(String payload) throws Exception {
        MessageDeliveredEvent event = objectMapper.readValue(payload, MessageDeliveredEvent.class);
        loggingHandler.onAnyEvent(payload);
        historyPersistenceHandler.onMessageDelivered(event);
    }

    // -----------------------------
    // UserAuthenticatedEvent
    // -----------------------------
    @KafkaListener(topics = "UserAuthenticatedEvent", groupId = "chat-consumers")
    public void onUserAuthenticated(String payload) throws Exception {
        UserAuthenticatedEvent event = objectMapper.readValue(payload, UserAuthenticatedEvent.class);
        loggingHandler.onAnyEvent(payload);
        // No handler needed yet — but included for completeness
    }

    // -----------------------------
    // UserJoinedRoomEvent
    // -----------------------------
    @KafkaListener(topics = "UserJoinedRoomEvent", groupId = "chat-consumers")
    public void onUserJoinedRoom(String payload) throws Exception {
        UserJoinedRoomEvent event = objectMapper.readValue(payload, UserJoinedRoomEvent.class);
        loggingHandler.onAnyEvent(payload);
        // Could update room membership here
    }

    // -----------------------------
    // UserLeftRoomEvent
    // -----------------------------
    @KafkaListener(topics = "UserLeftRoomEvent", groupId = "chat-consumers")
    public void onUserLeftRoom(String payload) throws Exception {
        UserLeftRoomEvent event = objectMapper.readValue(payload, UserLeftRoomEvent.class);
        loggingHandler.onAnyEvent(payload);
        // Could update room membership here
    }

    // -----------------------------
    // PresenceUpdatedEvent
    // -----------------------------
    @KafkaListener(topics = "PresenceUpdatedEvent", groupId = "chat-consumers")
    public void onPresenceUpdated(String payload) throws Exception {
        PresenceUpdatedEvent event = objectMapper.readValue(payload, PresenceUpdatedEvent.class);
        loggingHandler.onAnyEvent(payload);
        presenceHandler.onPresenceUpdated(event);
    }
}

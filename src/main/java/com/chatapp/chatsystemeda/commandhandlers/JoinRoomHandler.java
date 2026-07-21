package com.chatapp.chatsystemeda.commandhandlers;

import com.chatapp.chatsystemeda.commandbus.CommandHandler;
import com.chatapp.chatsystemeda.commands.JoinRoomCommand;
import com.chatapp.chatsystemeda.events.UserJoinedRoomEvent;
import com.chatapp.chatsystemeda.infrastructure.kafka.EventPublisher;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class JoinRoomHandler implements CommandHandler<JoinRoomCommand> {

    private final EventPublisher eventPublisher;

    public JoinRoomHandler(EventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    @Override
    public Object handle(JoinRoomCommand cmd) {
        UserJoinedRoomEvent event = new UserJoinedRoomEvent(
                cmd.getUserId(),
                cmd.getRoomId(),
                Instant.now()
        );
        eventPublisher.publish(event);
        return null;
    }
}

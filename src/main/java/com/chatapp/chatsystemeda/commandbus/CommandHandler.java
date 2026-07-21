package com.chatapp.chatsystemeda.commandbus;

public interface CommandHandler<T> {
    Object handle(T command);
}

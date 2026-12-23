package com.annimon.tgbotsmodule.api.methods.other;

import com.annimon.tgbotsmodule.api.methods.interfaces.ChatMessageMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.UserMethod;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.reactions.DeleteMessageReaction;

public class DeleteMessageReactionMethod implements
        ChatMessageMethod<DeleteMessageReactionMethod, Boolean>,
        UserMethod<DeleteMessageReactionMethod, Boolean> {

    private final DeleteMessageReaction.DeleteMessageReactionBuilder<?, ?> method;

    public DeleteMessageReactionMethod() {
        this(DeleteMessageReaction.builder());
    }

    public DeleteMessageReactionMethod(@NotNull DeleteMessageReaction.DeleteMessageReactionBuilder<?, ?> method) {
        this.method = method;
    }

    @Override
    public String getChatId() {
        return method.build().getChatId();
    }

    @Override
    public DeleteMessageReactionMethod setChatId(@NotNull String chatId) {
        method.chatId(chatId);
        return this;
    }

    @Override
    public Integer getMessageId() {
        return method.build().getMessageId();
    }

    @Override
    public DeleteMessageReactionMethod setMessageId(@NotNull Integer messageId) {
        method.messageId(messageId);
        return this;
    }

    @Override
    public Long getUserId() {
        return method.build().getUserId();
    }

    @Override
    public DeleteMessageReactionMethod setUserId(Long userId) {
        method.userId(userId);
        return this;
    }

    public Long getActorChatId() {
        return method.build().getActorChatId();
    }

    public DeleteMessageReactionMethod setActorChatId(Long actorChatId) {
        method.actorChatId(actorChatId);
        return this;
    }

    @Override
    public Boolean call(@NotNull CommonAbsSender sender) {
        return sender.call(method.build());
    }

    @Override
    public CompletableFuture<Boolean> callAsync(@NotNull CommonAbsSender sender) {
        return sender.callAsync(method.build());
    }
}

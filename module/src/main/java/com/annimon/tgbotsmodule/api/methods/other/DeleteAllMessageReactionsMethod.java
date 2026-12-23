package com.annimon.tgbotsmodule.api.methods.other;

import com.annimon.tgbotsmodule.api.methods.interfaces.ChatMemberMethod;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.reactions.DeleteAllMessageReactions;

public class DeleteAllMessageReactionsMethod implements ChatMemberMethod<DeleteAllMessageReactionsMethod, Boolean> {

    private final DeleteAllMessageReactions.DeleteAllMessageReactionsBuilder<?, ?> method;

    public DeleteAllMessageReactionsMethod() {
        this(DeleteAllMessageReactions.builder());
    }

    public DeleteAllMessageReactionsMethod(@NotNull DeleteAllMessageReactions.DeleteAllMessageReactionsBuilder<?, ?> method) {
        this.method = method;
    }

    @Override
    public String getChatId() {
        return method.build().getChatId();
    }

    @Override
    public DeleteAllMessageReactionsMethod setChatId(@NotNull String chatId) {
        method.chatId(chatId);
        return this;
    }

    @Override
    public Long getUserId() {
        return method.build().getUserId();
    }

    @Override
    public DeleteAllMessageReactionsMethod setUserId(Long userId) {
        method.userId(userId);
        return this;
    }

    public Long getActorChatId() {
        return method.build().getActorChatId();
    }

    public DeleteAllMessageReactionsMethod setActorChatId(Long actorChatId) {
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

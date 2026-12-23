package com.annimon.tgbotsmodule.api.methods.updatingmessages;

import com.annimon.tgbotsmodule.api.methods.interfaces.EphemeralMessageMethod;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.DeleteEphemeralMessage;

public class DeleteEphemeralMessageMethod implements EphemeralMessageMethod<DeleteEphemeralMessageMethod, Boolean> {

    private final DeleteEphemeralMessage.DeleteEphemeralMessageBuilder<?, ?> method;

    public DeleteEphemeralMessageMethod() {
        this(DeleteEphemeralMessage.builder());
    }

    public DeleteEphemeralMessageMethod(@NotNull DeleteEphemeralMessage.DeleteEphemeralMessageBuilder<?, ?> method) {
        this.method = method;
    }

    @Override
    public String getChatId() {
        return method.build().getChatId();
    }

    @Override
    public DeleteEphemeralMessageMethod setChatId(@NotNull String chatId) {
        method.chatId(chatId);
        return this;
    }

    @Override
    public Long getReceiverUserId() {
        return method.build().getReceiverUserId();
    }

    @Override
    public DeleteEphemeralMessageMethod setReceiverUserId(@NotNull Long receiverUserId) {
        method.receiverUserId(receiverUserId);
        return this;
    }

    @Override
    public Integer getEphemeralMessageId() {
        return method.build().getEphemeralMessageId();
    }

    @Override
    public DeleteEphemeralMessageMethod setEphemeralMessageId(@NotNull Integer ephemeralMessageId) {
        method.ephemeralMessageId(ephemeralMessageId);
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

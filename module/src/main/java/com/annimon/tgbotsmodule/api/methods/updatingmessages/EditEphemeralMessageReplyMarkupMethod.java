package com.annimon.tgbotsmodule.api.methods.updatingmessages;

import com.annimon.tgbotsmodule.api.methods.interfaces.EphemeralMessageMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.InlineKeyboardMarkupMethod;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditEphemeralMessageReplyMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;

public class EditEphemeralMessageReplyMarkupMethod implements
        EphemeralMessageMethod<EditEphemeralMessageReplyMarkupMethod, Boolean>,
        InlineKeyboardMarkupMethod<EditEphemeralMessageReplyMarkupMethod, Boolean> {

    private final EditEphemeralMessageReplyMarkup.EditEphemeralMessageReplyMarkupBuilder<?, ?> method;

    public EditEphemeralMessageReplyMarkupMethod() {
        this(EditEphemeralMessageReplyMarkup.builder());
    }

    public EditEphemeralMessageReplyMarkupMethod(@NotNull EditEphemeralMessageReplyMarkup.EditEphemeralMessageReplyMarkupBuilder<?, ?> method) {
        this.method = method;
    }

    @Override
    public String getChatId() {
        return method.build().getChatId();
    }

    @Override
    public EditEphemeralMessageReplyMarkupMethod setChatId(@NotNull String chatId) {
        method.chatId(chatId);
        return this;
    }

    @Override
    public Long getReceiverUserId() {
        return method.build().getReceiverUserId();
    }

    @Override
    public EditEphemeralMessageReplyMarkupMethod setReceiverUserId(@NotNull Long receiverUserId) {
        method.receiverUserId(receiverUserId);
        return this;
    }

    @Override
    public Integer getEphemeralMessageId() {
        return method.build().getEphemeralMessageId();
    }

    @Override
    public EditEphemeralMessageReplyMarkupMethod setEphemeralMessageId(@NotNull Integer ephemeralMessageId) {
        method.ephemeralMessageId(ephemeralMessageId);
        return this;
    }

    @Override
    public InlineKeyboardMarkup getReplyMarkup() {
        return method.build().getReplyMarkup();
    }

    @Override
    public EditEphemeralMessageReplyMarkupMethod setReplyMarkup(InlineKeyboardMarkup replyMarkup) {
        method.replyMarkup(replyMarkup);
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

package com.annimon.tgbotsmodule.api.methods.updatingmessages;

import com.annimon.tgbotsmodule.api.methods.interfaces.EphemeralMessageMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.InlineKeyboardMarkupMethod;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditEphemeralMessageMedia;
import org.telegram.telegrambots.meta.api.objects.media.InputMedia;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;

public class EditEphemeralMessageMediaMethod implements
        EphemeralMessageMethod<EditEphemeralMessageMediaMethod, Boolean>,
        InlineKeyboardMarkupMethod<EditEphemeralMessageMediaMethod, Boolean> {

    private final EditEphemeralMessageMedia.EditEphemeralMessageMediaBuilder<?, ?> method;

    public EditEphemeralMessageMediaMethod() {
        this(EditEphemeralMessageMedia.builder());
    }

    public EditEphemeralMessageMediaMethod(@NotNull EditEphemeralMessageMedia.EditEphemeralMessageMediaBuilder<?, ?> method) {
        this.method = method;
    }

    @Override
    public String getChatId() {
        return method.build().getChatId();
    }

    @Override
    public EditEphemeralMessageMediaMethod setChatId(@NotNull String chatId) {
        method.chatId(chatId);
        return this;
    }

    @Override
    public Long getReceiverUserId() {
        return method.build().getReceiverUserId();
    }

    @Override
    public EditEphemeralMessageMediaMethod setReceiverUserId(@NotNull Long receiverUserId) {
        method.receiverUserId(receiverUserId);
        return this;
    }

    @Override
    public Integer getEphemeralMessageId() {
        return method.build().getEphemeralMessageId();
    }

    @Override
    public EditEphemeralMessageMediaMethod setEphemeralMessageId(@NotNull Integer ephemeralMessageId) {
        method.ephemeralMessageId(ephemeralMessageId);
        return this;
    }

    @Override
    public InlineKeyboardMarkup getReplyMarkup() {
        return method.build().getReplyMarkup();
    }

    @Override
    public EditEphemeralMessageMediaMethod setReplyMarkup(InlineKeyboardMarkup replyMarkup) {
        method.replyMarkup(replyMarkup);
        return this;
    }

    public InputMedia getMedia() {
        return method.build().getMedia();
    }

    public EditEphemeralMessageMediaMethod setMedia(@NotNull InputMedia media) {
        method.media(media);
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

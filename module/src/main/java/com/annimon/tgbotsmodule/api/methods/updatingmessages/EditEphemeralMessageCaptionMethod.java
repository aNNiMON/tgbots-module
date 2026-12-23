package com.annimon.tgbotsmodule.api.methods.updatingmessages;

import com.annimon.tgbotsmodule.api.methods.interfaces.CaptionAboveMediaMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.CaptionMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.EphemeralMessageMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.InlineKeyboardMarkupMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.ParseModeMethod;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditEphemeralMessageCaption;
import org.telegram.telegrambots.meta.api.objects.MessageEntity;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;

public class EditEphemeralMessageCaptionMethod implements
        EphemeralMessageMethod<EditEphemeralMessageCaptionMethod, Boolean>,
        InlineKeyboardMarkupMethod<EditEphemeralMessageCaptionMethod, Boolean>,
        ParseModeMethod<EditEphemeralMessageCaptionMethod, Boolean>,
        CaptionMethod<EditEphemeralMessageCaptionMethod, Boolean>,
        CaptionAboveMediaMethod<EditEphemeralMessageCaptionMethod, Boolean> {

    private final EditEphemeralMessageCaption.EditEphemeralMessageCaptionBuilder<?, ?> method;

    public EditEphemeralMessageCaptionMethod() {
        this(EditEphemeralMessageCaption.builder());
    }

    public EditEphemeralMessageCaptionMethod(@NotNull EditEphemeralMessageCaption.EditEphemeralMessageCaptionBuilder<?, ?> method) {
        this.method = method;
    }

    @Override
    public String getChatId() {
        return method.build().getChatId();
    }

    @Override
    public EditEphemeralMessageCaptionMethod setChatId(@NotNull String chatId) {
        method.chatId(chatId);
        return this;
    }

    @Override
    public Long getReceiverUserId() {
        return method.build().getReceiverUserId();
    }

    @Override
    public EditEphemeralMessageCaptionMethod setReceiverUserId(@NotNull Long receiverUserId) {
        method.receiverUserId(receiverUserId);
        return this;
    }

    @Override
    public Integer getEphemeralMessageId() {
        return method.build().getEphemeralMessageId();
    }

    @Override
    public EditEphemeralMessageCaptionMethod setEphemeralMessageId(@NotNull Integer ephemeralMessageId) {
        method.ephemeralMessageId(ephemeralMessageId);
        return this;
    }

    @Override
    public InlineKeyboardMarkup getReplyMarkup() {
        return method.build().getReplyMarkup();
    }

    @Override
    public EditEphemeralMessageCaptionMethod setReplyMarkup(InlineKeyboardMarkup replyMarkup) {
        method.replyMarkup(replyMarkup);
        return this;
    }

    @Override
    public String getParseMode() {
        return method.build().getParseMode();
    }

    @Override
    public EditEphemeralMessageCaptionMethod setParseMode(String parseMode) {
        method.parseMode(parseMode);
        return this;
    }

    @Override
    public List<MessageEntity> getEntities() {
        return method.build().getCaptionEntities();
    }

    @Override
    public EditEphemeralMessageCaptionMethod setEntities(@NotNull List<MessageEntity> entities) {
        // Builder appends to the list
        method.clearCaptionEntities();
        method.captionEntities(entities);
        return this;
    }

    @Override
    public String getCaption() {
        return method.build().getCaption();
    }

    @Override
    public EditEphemeralMessageCaptionMethod setCaption(String caption) {
        method.caption(caption);
        return this;
    }

    @Override
    public Boolean getShowCaptionAboveMedia() {
        return method.build().getShowCaptionAboveMedia();
    }

    @Override
    public EditEphemeralMessageCaptionMethod setShowCaptionAboveMedia(Boolean showCaptionAboveMedia) {
        method.showCaptionAboveMedia(showCaptionAboveMedia);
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

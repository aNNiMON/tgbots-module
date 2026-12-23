package com.annimon.tgbotsmodule.api.methods.updatingmessages;

import com.annimon.tgbotsmodule.api.methods.interfaces.EphemeralMessageMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.InlineKeyboardMarkupMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.ParseModeMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.TextMethod;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditEphemeralMessageText;
import org.telegram.telegrambots.meta.api.objects.LinkPreviewOptions;
import org.telegram.telegrambots.meta.api.objects.MessageEntity;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.richtext.InputRichMessage;

public class EditEphemeralMessageTextMethod implements
        EphemeralMessageMethod<EditEphemeralMessageTextMethod, Boolean>,
        InlineKeyboardMarkupMethod<EditEphemeralMessageTextMethod, Boolean>,
        ParseModeMethod<EditEphemeralMessageTextMethod, Boolean>,
        TextMethod<EditEphemeralMessageTextMethod, Boolean> {

    private final EditEphemeralMessageText.EditEphemeralMessageTextBuilder<?, ?> method;

    public EditEphemeralMessageTextMethod() {
        this(EditEphemeralMessageText.builder());
    }

    public EditEphemeralMessageTextMethod(@NotNull EditEphemeralMessageText.EditEphemeralMessageTextBuilder<?, ?> method) {
        this.method = method;
    }

    @Override
    public String getChatId() {
        return method.build().getChatId();
    }

    @Override
    public EditEphemeralMessageTextMethod setChatId(@NotNull String chatId) {
        method.chatId(chatId);
        return this;
    }

    @Override
    public Long getReceiverUserId() {
        return method.build().getReceiverUserId();
    }

    @Override
    public EditEphemeralMessageTextMethod setReceiverUserId(@NotNull Long receiverUserId) {
        method.receiverUserId(receiverUserId);
        return this;
    }

    @Override
    public Integer getEphemeralMessageId() {
        return method.build().getEphemeralMessageId();
    }

    @Override
    public EditEphemeralMessageTextMethod setEphemeralMessageId(@NotNull Integer ephemeralMessageId) {
        method.ephemeralMessageId(ephemeralMessageId);
        return this;
    }

    @Override
    public InlineKeyboardMarkup getReplyMarkup() {
        return method.build().getReplyMarkup();
    }

    @Override
    public EditEphemeralMessageTextMethod setReplyMarkup(InlineKeyboardMarkup replyMarkup) {
        method.replyMarkup(replyMarkup);
        return this;
    }

    @Override
    public String getParseMode() {
        return method.build().getParseMode();
    }

    @Override
    public EditEphemeralMessageTextMethod setParseMode(String parseMode) {
        method.parseMode(parseMode);
        return this;
    }

    @Override
    public List<MessageEntity> getEntities() {
        return method.build().getEntities();
    }

    @Override
    public EditEphemeralMessageTextMethod setEntities(@NotNull List<MessageEntity> entities) {
        // Builder appends to the list
        method.clearEntities();
        method.entities(entities);
        return this;
    }

    @Override
    public String getText() {
        return method.build().getText();
    }

    @Override
    public EditEphemeralMessageTextMethod setText(@NotNull String text) {
        method.text(text);
        // Clear rich message
        method.richMessage(null);
        return this;
    }

    public InputRichMessage getRichMessage() {
        return method.build().getRichMessage();
    }

    public EditEphemeralMessageTextMethod setRichMessage(@NotNull InputRichMessage richMessage) {
        method.richMessage(richMessage);
        // Clear text
        method.text(null);
        return this;
    }

    public LinkPreviewOptions getLinkPreviewOptions() {
        return method.build().getLinkPreviewOptions();
    }

    public EditEphemeralMessageTextMethod setLinkPreviewOptions(LinkPreviewOptions options) {
        method.linkPreviewOptions(options);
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

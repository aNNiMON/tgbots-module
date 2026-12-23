package com.annimon.tgbotsmodule.api.methods.updatingmessages;

import com.annimon.tgbotsmodule.api.methods.interfaces.InlineOrChatMessageMethod;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageWidgetData;

public class EditMessageWidgetDataMethod implements InlineOrChatMessageMethod<EditMessageWidgetDataMethod, Boolean> {

    private final EditMessageWidgetData.EditMessageWidgetDataBuilder<?, ?> method;

    public EditMessageWidgetDataMethod() {
        this(EditMessageWidgetData.builder());
    }

    public EditMessageWidgetDataMethod(@NotNull EditMessageWidgetData.EditMessageWidgetDataBuilder<?, ?> method) {
        this.method = method;
    }

    @Override
    public String getChatId() {
        return method.build().getChatId();
    }

    @Override
    public EditMessageWidgetDataMethod setChatId(@NotNull String chatId) {
        method.chatId(chatId);
        // Clear inline message id
        method.inlineMessageId(null);
        return this;
    }

    @Override
    public Integer getMessageId() {
        return method.build().getMessageId();
    }

    @Override
    public EditMessageWidgetDataMethod setMessageId(@NotNull Integer messageId) {
        method.messageId(messageId);
        // Clear inline message id
        method.inlineMessageId(null);
        return this;
    }

    @Override
    public String getInlineMessageId() {
        return method.build().getInlineMessageId();
    }

    @Override
    public EditMessageWidgetDataMethod setInlineMessageId(@NotNull String inlineMessageId) {
        method.inlineMessageId(inlineMessageId);
        // Clear chat id and message id
        method.chatId((String) null);
        method.messageId(null);
        return this;
    }

    public String getPublicData() {
        return method.build().getPublicData();
    }

    public EditMessageWidgetDataMethod setPublicData(String publicData) {
        method.publicData(publicData);
        return this;
    }

    public String getChatData() {
        return method.build().getChatData();
    }

    public EditMessageWidgetDataMethod setChatData(String chatData) {
        method.chatData(chatData);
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

package com.annimon.tgbotsmodule.api.methods.send;

import com.annimon.tgbotsmodule.api.methods.interfaces.ChatMessageThreadMethod;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.send.SendRichMessageDraft;
import org.telegram.telegrambots.meta.api.objects.richtext.InputRichMessage;

public class SendRichMessageDraftMethod implements ChatMessageThreadMethod<SendRichMessageDraftMethod, Boolean> {

    private final SendRichMessageDraft.SendRichMessageDraftBuilder<?, ?> method;

    public SendRichMessageDraftMethod() {
        this(SendRichMessageDraft.builder());
    }

    public SendRichMessageDraftMethod(@NotNull SendRichMessageDraft.SendRichMessageDraftBuilder<?, ?> method) {
        this.method = method;
    }

    @Override
    public String getChatId() {
        return Long.toString(method.build().getChatId());
    }

    @Override
    public SendRichMessageDraftMethod setChatId(@NotNull String chatId) {
        method.chatId(Long.parseLong(chatId));
        return this;
    }

    @Override
    public Integer getMessageThreadId() {
        return method.build().getMessageThreadId();
    }

    @Override
    public SendRichMessageDraftMethod setMessageThreadId(Integer messageThreadId) {
        method.messageThreadId(messageThreadId);
        return this;
    }

    public Integer getDraftId() {
        return method.build().getDraftId();
    }

    public SendRichMessageDraftMethod setDraftId(@NotNull Integer draftId) {
        method.draftId(draftId);
        return this;
    }

    public InputRichMessage getRichMessage() {
        return method.build().getRichMessage();
    }

    public SendRichMessageDraftMethod setRichMessage(@NotNull InputRichMessage richMessage) {
        method.richMessage(richMessage);
        return this;
    }

    public Boolean getCanStop() {
        return method.build().getCanStop();
    }

    public SendRichMessageDraftMethod setCanStop(Boolean canStop) {
        method.canStop(canStop);
        return this;
    }

    public Boolean getKeepOnStop() {
        return method.build().getKeepOnStop();
    }

    public SendRichMessageDraftMethod setKeepOnStop(Boolean keepOnStop) {
        method.keepOnStop(keepOnStop);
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

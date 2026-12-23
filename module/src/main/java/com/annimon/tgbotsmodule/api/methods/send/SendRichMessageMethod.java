package com.annimon.tgbotsmodule.api.methods.send;

import com.annimon.tgbotsmodule.api.methods.interfaces.AllowPaidBroadcastMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.BusinessConnectionMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.DirectMessageTopicMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.EphemeralMessageParametersMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.MessageEffectMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.ProtectedContentMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.ReplyMarkupMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.ReplyParametersMessageMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.SuggestedPostParametersMethod;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.send.SendRichMessage;
import org.telegram.telegrambots.meta.api.objects.ReplyParameters;
import org.telegram.telegrambots.meta.api.objects.ephemeral.EphemeralMessageParameters;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboard;
import org.telegram.telegrambots.meta.api.objects.richtext.InputRichMessage;
import org.telegram.telegrambots.meta.api.objects.suggestedpost.SuggestedPostParameters;

public class SendRichMessageMethod implements
        ReplyParametersMessageMethod<SendRichMessageMethod, Message>,
        ReplyMarkupMethod<SendRichMessageMethod, Message>,
        ProtectedContentMethod<SendRichMessageMethod, Message>,
        AllowPaidBroadcastMethod<SendRichMessageMethod, Message>,
        MessageEffectMethod<SendRichMessageMethod, Message>,
        DirectMessageTopicMethod<SendRichMessageMethod, Message>,
        SuggestedPostParametersMethod<SendRichMessageMethod, Message>,
        EphemeralMessageParametersMethod<SendRichMessageMethod, Message>,
        BusinessConnectionMethod<SendRichMessageMethod, Message> {

    private final SendRichMessage.SendRichMessageBuilder<?, ?> method;

    public SendRichMessageMethod() {
        this(SendRichMessage.builder());
    }

    public SendRichMessageMethod(@NotNull SendRichMessage.SendRichMessageBuilder<?, ?> method) {
        this.method = method;
    }

    @Override
    public String getChatId() {
        return method.build().getChatId();
    }

    @Override
    public SendRichMessageMethod setChatId(@NotNull String chatId) {
        method.chatId(chatId);
        return this;
    }

    @Override
    public Integer getMessageThreadId() {
        return method.build().getMessageThreadId();
    }

    @Override
    public SendRichMessageMethod setMessageThreadId(Integer messageThreadId) {
        method.messageThreadId(messageThreadId);
        return this;
    }

    public InputRichMessage getRichMessage() {
        return method.build().getRichMessage();
    }

    public SendRichMessageMethod setRichMessage(@NotNull InputRichMessage richMessage) {
        method.richMessage(richMessage);
        return this;
    }

    @Override
    public boolean isNotificationDisabled() {
        return Boolean.TRUE.equals(method.build().getDisableNotification());
    }

    @Override
    public SendRichMessageMethod enableNotification() {
        method.disableNotification(false);
        return this;
    }

    @Override
    public SendRichMessageMethod disableNotification() {
        method.disableNotification(true);
        return this;
    }

    @Override
    public ReplyKeyboard getReplyMarkup() {
        return method.build().getReplyMarkup();
    }

    @Override
    public SendRichMessageMethod setReplyMarkup(ReplyKeyboard replyMarkup) {
        method.replyMarkup(replyMarkup);
        return this;
    }

    @Override
    public Boolean getProtectContent() {
        return method.build().getProtectContent();
    }

    @Override
    public SendRichMessageMethod setProtectContent(Boolean protectContent) {
        method.protectContent(protectContent);
        return this;
    }

    @Override
    public ReplyParameters getReplyParameters() {
        return method.build().getReplyParameters();
    }

    @Override
    public SendRichMessageMethod setReplyParameters(@NotNull ReplyParameters replyParameters) {
        method.replyParameters(replyParameters);
        return this;
    }

    @Override
    public String getMessageEffectId() {
        return method.build().getMessageEffectId();
    }

    @Override
    public SendRichMessageMethod setMessageEffectId(String messageEffectId) {
        method.messageEffectId(messageEffectId);
        return this;
    }

    @Override
    public String getBusinessConnectionId() {
        return method.build().getBusinessConnectionId();
    }

    @Override
    public SendRichMessageMethod setBusinessConnectionId(String id) {
        method.businessConnectionId(id);
        return this;
    }

    @Override
    public Boolean getAllowPaidBroadcast() {
        return method.build().getAllowPaidBroadcast();
    }

    @Override
    public SendRichMessageMethod setAllowPaidBroadcast(Boolean flag) {
        method.allowPaidBroadcast(flag);
        return this;
    }

    @Override
    public Integer getDirectMessagesTopicId() {
        return method.build().getDirectMessagesTopicId();
    }

    @Override
    public SendRichMessageMethod setDirectMessagesTopicId(Integer topicId) {
        method.directMessagesTopicId(topicId);
        return this;
    }

    @Override
    public SuggestedPostParameters getSuggestedPostParameters() {
        return method.build().getSuggestedPostParameters();
    }

    @Override
    public SendRichMessageMethod setSuggestedPostParameters(SuggestedPostParameters parameters) {
        method.suggestedPostParameters(parameters);
        return this;
    }

    @Override
    public EphemeralMessageParameters getEphemeralMessageParameters() {
        return method.build().getEphemeralMessageParameters();
    }

    @Override
    public SendRichMessageMethod setEphemeralMessageParameters(EphemeralMessageParameters parameters) {
        method.ephemeralMessageParameters(parameters);
        return this;
    }

    @Override
    public Message call(@NotNull CommonAbsSender sender) {
        return sender.call(method.build());
    }

    @Override
    public CompletableFuture<Message> callAsync(@NotNull CommonAbsSender sender) {
        return sender.callAsync(method.build());
    }
}

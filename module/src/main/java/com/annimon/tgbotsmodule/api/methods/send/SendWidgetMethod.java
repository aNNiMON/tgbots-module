package com.annimon.tgbotsmodule.api.methods.send;

import com.annimon.tgbotsmodule.api.methods.interfaces.AllowPaidBroadcastMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.CaptionAboveMediaMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.CaptionMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.MessageEffectMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.ParseModeMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.ProtectedContentMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.ReplyMarkupMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.ReplyParametersMessageMethod;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.send.SendWidget;
import org.telegram.telegrambots.meta.api.objects.MessageEntity;
import org.telegram.telegrambots.meta.api.objects.ReplyParameters;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboard;

public class SendWidgetMethod implements
        ReplyParametersMessageMethod<SendWidgetMethod, Message>,
        ReplyMarkupMethod<SendWidgetMethod, Message>,
        ParseModeMethod<SendWidgetMethod, Message>,
        CaptionMethod<SendWidgetMethod, Message>,
        CaptionAboveMediaMethod<SendWidgetMethod, Message>,
        ProtectedContentMethod<SendWidgetMethod, Message>,
        AllowPaidBroadcastMethod<SendWidgetMethod, Message>,
        MessageEffectMethod<SendWidgetMethod, Message> {

    private final SendWidget.SendWidgetBuilder<?, ?> method;

    public SendWidgetMethod() {
        this(SendWidget.builder());
    }

    public SendWidgetMethod(@NotNull SendWidget.SendWidgetBuilder<?, ?> method) {
        this.method = method;
    }

    @Override
    public String getChatId() {
        return method.build().getChatId();
    }

    @Override
    public SendWidgetMethod setChatId(@NotNull String chatId) {
        method.chatId(chatId);
        return this;
    }

    @Override
    public Integer getMessageThreadId() {
        return method.build().getMessageThreadId();
    }

    @Override
    public SendWidgetMethod setMessageThreadId(Integer messageThreadId) {
        method.messageThreadId(messageThreadId);
        return this;
    }

    public String getHtml() {
        return method.build().getHtml();
    }

    public SendWidgetMethod setHtml(@NotNull String html) {
        method.html(html);
        return this;
    }

    public Integer getWidth() {
        return method.build().getWidth();
    }

    public SendWidgetMethod setWidth(Integer width) {
        method.width(width);
        return this;
    }

    public Integer getHeight() {
        return method.build().getHeight();
    }

    public SendWidgetMethod setHeight(Integer height) {
        method.height(height);
        return this;
    }

    public String getPublicData() {
        return method.build().getPublicData();
    }

    public SendWidgetMethod setPublicData(String publicData) {
        method.publicData(publicData);
        return this;
    }

    public String getChatData() {
        return method.build().getChatData();
    }

    public SendWidgetMethod setChatData(String chatData) {
        method.chatData(chatData);
        return this;
    }

    public Boolean getAllowQueries() {
        return method.build().getAllowQueries();
    }

    public SendWidgetMethod setAllowQueries(Boolean allowQueries) {
        method.allowQueries(allowQueries);
        return this;
    }

    public Boolean isShared() {
        return method.build().getIsShared();
    }

    public SendWidgetMethod setIsShared(Boolean isShared) {
        method.isShared(isShared);
        return this;
    }

    @Override
    public String getParseMode() {
        return method.build().getParseMode();
    }

    @Override
    public SendWidgetMethod setParseMode(String parseMode) {
        method.parseMode(parseMode);
        return this;
    }

    @Override
    public List<MessageEntity> getEntities() {
        return method.build().getCaptionEntities();
    }

    @Override
    public SendWidgetMethod setEntities(List<MessageEntity> entities) {
        method.captionEntities(entities);
        return this;
    }

    @Override
    public String getCaption() {
        return method.build().getCaption();
    }

    @Override
    public SendWidgetMethod setCaption(String caption) {
        method.caption(caption);
        return this;
    }

    @Override
    public Boolean getShowCaptionAboveMedia() {
        return method.build().getShowCaptionAboveMedia();
    }

    @Override
    public SendWidgetMethod setShowCaptionAboveMedia(Boolean showCaptionAboveMedia) {
        method.showCaptionAboveMedia(showCaptionAboveMedia);
        return this;
    }

    @Override
    public boolean isNotificationDisabled() {
        return Boolean.TRUE.equals(method.build().getDisableNotification());
    }

    @Override
    public SendWidgetMethod enableNotification() {
        method.disableNotification(false);
        return this;
    }

    @Override
    public SendWidgetMethod disableNotification() {
        method.disableNotification(true);
        return this;
    }

    @Override
    public ReplyKeyboard getReplyMarkup() {
        return method.build().getReplyMarkup();
    }

    @Override
    public SendWidgetMethod setReplyMarkup(ReplyKeyboard replyMarkup) {
        method.replyMarkup(replyMarkup);
        return this;
    }

    @Override
    public Boolean getProtectContent() {
        return method.build().getProtectContent();
    }

    @Override
    public SendWidgetMethod setProtectContent(Boolean protectContent) {
        method.protectContent(protectContent);
        return this;
    }

    @Override
    public ReplyParameters getReplyParameters() {
        return method.build().getReplyParameters();
    }

    @Override
    public SendWidgetMethod setReplyParameters(@NotNull ReplyParameters replyParameters) {
        method.replyParameters(replyParameters);
        return this;
    }

    @Override
    public String getMessageEffectId() {
        return method.build().getMessageEffectId();
    }

    @Override
    public SendWidgetMethod setMessageEffectId(String messageEffectId) {
        method.messageEffectId(messageEffectId);
        return this;
    }

    @Override
    public Boolean getAllowPaidBroadcast() {
        return method.build().getAllowPaidBroadcast();
    }

    @Override
    public SendWidgetMethod setAllowPaidBroadcast(Boolean flag) {
        method.allowPaidBroadcast(flag);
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

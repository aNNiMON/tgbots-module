package com.annimon.tgbotsmodule.api.methods.send;

import com.annimon.tgbotsmodule.api.methods.interfaces.AllowPaidBroadcastMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.BusinessConnectionMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.CaptionAboveMediaMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.CaptionMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.DirectMessageTopicMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.EphemeralMessageParametersMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.InputFileMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.MessageEffectMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.ParseModeMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.ProtectedContentMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.ReplyMarkupMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.ReplyParametersMessageMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.SpoilerMethod;
import com.annimon.tgbotsmodule.api.methods.interfaces.SuggestedPostParametersMethod;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.send.SendLivePhoto;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.MessageEntity;
import org.telegram.telegrambots.meta.api.objects.ReplyParameters;
import org.telegram.telegrambots.meta.api.objects.ephemeral.EphemeralMessageParameters;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboard;
import org.telegram.telegrambots.meta.api.objects.suggestedpost.SuggestedPostParameters;

public class SendLivePhotoMethod implements
        ReplyParametersMessageMethod<SendLivePhotoMethod, Message>,
        ReplyMarkupMethod<SendLivePhotoMethod, Message>,
        InputFileMethod<SendLivePhotoMethod, Message>,
        ParseModeMethod<SendLivePhotoMethod, Message>,
        CaptionMethod<SendLivePhotoMethod, Message>,
        CaptionAboveMediaMethod<SendLivePhotoMethod, Message>,
        SpoilerMethod<SendLivePhotoMethod, Message>,
        ProtectedContentMethod<SendLivePhotoMethod, Message>,
        AllowPaidBroadcastMethod<SendLivePhotoMethod, Message>,
        MessageEffectMethod<SendLivePhotoMethod, Message>,
        DirectMessageTopicMethod<SendLivePhotoMethod, Message>,
        SuggestedPostParametersMethod<SendLivePhotoMethod, Message>,
        EphemeralMessageParametersMethod<SendLivePhotoMethod, Message>,
        BusinessConnectionMethod<SendLivePhotoMethod, Message> {

    private final SendLivePhoto.SendLivePhotoBuilder<?, ?> method;

    public SendLivePhotoMethod() {
        this(SendLivePhoto.builder());
    }

    public SendLivePhotoMethod(@NotNull SendLivePhoto.SendLivePhotoBuilder<?, ?> method) {
        this.method = method;
    }

    @Override
    public String getChatId() {
        return method.build().getChatId();
    }

    @Override
    public SendLivePhotoMethod setChatId(@NotNull String chatId) {
        method.chatId(chatId);
        return this;
    }

    @Override
    public Integer getMessageThreadId() {
        return method.build().getMessageThreadId();
    }

    @Override
    public SendLivePhotoMethod setMessageThreadId(Integer messageThreadId) {
        method.messageThreadId(messageThreadId);
        return this;
    }

    @Override
    public boolean isNotificationDisabled() {
        return Boolean.TRUE.equals(method.build().getDisableNotification());
    }

    @Override
    public SendLivePhotoMethod enableNotification() {
        method.disableNotification(false);
        return this;
    }

    @Override
    public SendLivePhotoMethod disableNotification() {
        method.disableNotification(true);
        return this;
    }

    @Override
    public ReplyKeyboard getReplyMarkup() {
        return method.build().getReplyMarkup();
    }

    @Override
    public SendLivePhotoMethod setReplyMarkup(ReplyKeyboard replyMarkup) {
        method.replyMarkup(replyMarkup);
        return this;
    }

    @Override
    public InputFile getFile() {
        return method.build().getLivePhoto();
    }

    @Override
    public SendLivePhotoMethod setFile(@NotNull InputFile file) {
        method.livePhoto(file);
        return this;
    }

    public InputFile getPhoto() {
        return method.build().getPhoto();
    }

    public SendLivePhotoMethod setPhoto(@NotNull InputFile photo) {
        method.photo(photo);
        return this;
    }

    @Override
    public String getParseMode() {
        return method.build().getParseMode();
    }

    @Override
    public SendLivePhotoMethod setParseMode(String parseMode) {
        method.parseMode(parseMode);
        return this;
    }

    @Override
    public List<MessageEntity> getEntities() {
        return method.build().getCaptionEntities();
    }

    @Override
    public SendLivePhotoMethod setEntities(List<MessageEntity> entities) {
        method.captionEntities(entities);
        return this;
    }

    @Override
    public String getCaption() {
        return method.build().getCaption();
    }

    @Override
    public SendLivePhotoMethod setCaption(String caption) {
        method.caption(caption);
        return this;
    }

    @Override
    public Boolean getShowCaptionAboveMedia() {
        return method.build().getShowCaptionAboveMedia();
    }

    @Override
    public SendLivePhotoMethod setShowCaptionAboveMedia(Boolean showCaptionAboveMedia) {
        method.showCaptionAboveMedia(showCaptionAboveMedia);
        return this;
    }

    @Override
    public Boolean getHasSpoiler() {
        return method.build().getHasSpoiler();
    }

    @Override
    public SendLivePhotoMethod setHasSpoiler(Boolean spoiler) {
        method.hasSpoiler(spoiler);
        return this;
    }

    @Override
    public Boolean getProtectContent() {
        return method.build().getProtectContent();
    }

    @Override
    public SendLivePhotoMethod setProtectContent(Boolean protectContent) {
        method.protectContent(protectContent);
        return this;
    }

    @Override
    public ReplyParameters getReplyParameters() {
        return method.build().getReplyParameters();
    }

    @Override
    public SendLivePhotoMethod setReplyParameters(@NotNull ReplyParameters replyParameters) {
        method.replyParameters(replyParameters);
        return this;
    }

    @Override
    public String getMessageEffectId() {
        return method.build().getMessageEffectId();
    }

    @Override
    public SendLivePhotoMethod setMessageEffectId(String messageEffectId) {
        method.messageEffectId(messageEffectId);
        return this;
    }

    @Override
    public String getBusinessConnectionId() {
        return method.build().getBusinessConnectionId();
    }

    @Override
    public SendLivePhotoMethod setBusinessConnectionId(String id) {
        method.businessConnectionId(id);
        return this;
    }

    @Override
    public Boolean getAllowPaidBroadcast() {
        return method.build().getAllowPaidBroadcast();
    }

    @Override
    public SendLivePhotoMethod setAllowPaidBroadcast(Boolean flag) {
        method.allowPaidBroadcast(flag);
        return this;
    }

    @Override
    public Integer getDirectMessagesTopicId() {
        return method.build().getDirectMessagesTopicId();
    }

    @Override
    public SendLivePhotoMethod setDirectMessagesTopicId(Integer topicId) {
        method.directMessagesTopicId(topicId);
        return this;
    }

    @Override
    public SuggestedPostParameters getSuggestedPostParameters() {
        return method.build().getSuggestedPostParameters();
    }

    @Override
    public SendLivePhotoMethod setSuggestedPostParameters(SuggestedPostParameters parameters) {
        method.suggestedPostParameters(parameters);
        return this;
    }

    @Override
    public EphemeralMessageParameters getEphemeralMessageParameters() {
        return method.build().getEphemeralMessageParameters();
    }

    @Override
    public SendLivePhotoMethod setEphemeralMessageParameters(EphemeralMessageParameters parameters) {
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

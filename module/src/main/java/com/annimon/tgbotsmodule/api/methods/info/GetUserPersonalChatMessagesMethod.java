package com.annimon.tgbotsmodule.api.methods.info;

import com.annimon.tgbotsmodule.api.methods.interfaces.UserMethod;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.user.GetUserPersonalChatMessages;
import org.telegram.telegrambots.meta.api.objects.message.Message;

public class GetUserPersonalChatMessagesMethod implements UserMethod<GetUserPersonalChatMessagesMethod, ArrayList<Message>> {

    private final GetUserPersonalChatMessages.GetUserPersonalChatMessagesBuilder<?, ?> method;

    public GetUserPersonalChatMessagesMethod() {
        this(GetUserPersonalChatMessages.builder());
    }

    public GetUserPersonalChatMessagesMethod(@NotNull GetUserPersonalChatMessages.GetUserPersonalChatMessagesBuilder<?, ?> method) {
        this.method = method;
    }

    @Override
    public Long getUserId() {
        return method.build().getUserId();
    }

    @Override
    public GetUserPersonalChatMessagesMethod setUserId(@NotNull Long userId) {
        method.userId(userId);
        return this;
    }

    public Integer getLimit() {
        return method.build().getLimit();
    }

    public GetUserPersonalChatMessagesMethod setLimit(@NotNull Integer limit) {
        method.limit(limit);
        return this;
    }

    @Override
    public ArrayList<Message> call(@NotNull CommonAbsSender sender) {
        return sender.call(method.build());
    }

    @Override
    public CompletableFuture<ArrayList<Message>> callAsync(@NotNull CommonAbsSender sender) {
        return sender.callAsync(method.build());
    }
}

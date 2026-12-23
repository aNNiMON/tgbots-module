package com.annimon.tgbotsmodule.api.methods.administration;

import com.annimon.tgbotsmodule.api.methods.interfaces.Method;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.webapp.SendChatJoinRequestWebApp;

public class SendChatJoinRequestWebAppMethod implements Method<Boolean> {

    private final SendChatJoinRequestWebApp.SendChatJoinRequestWebAppBuilder<?, ?> method;

    public SendChatJoinRequestWebAppMethod() {
        this(SendChatJoinRequestWebApp.builder());
    }

    public SendChatJoinRequestWebAppMethod(@NotNull SendChatJoinRequestWebApp.SendChatJoinRequestWebAppBuilder<?, ?> method) {
        this.method = method;
    }

    public String getChatJoinRequestQueryId() {
        return method.build().getChatJoinRequestQueryId();
    }

    public SendChatJoinRequestWebAppMethod setChatJoinRequestQueryId(@NotNull String chatJoinRequestQueryId) {
        method.chatJoinRequestQueryId(chatJoinRequestQueryId);
        return this;
    }

    public String getWebAppUrl() {
        return method.build().getWebAppUrl();
    }

    public SendChatJoinRequestWebAppMethod setWebAppUrl(@NotNull String webAppUrl) {
        method.webAppUrl(webAppUrl);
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

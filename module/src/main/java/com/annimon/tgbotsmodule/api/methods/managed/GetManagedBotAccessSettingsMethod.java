package com.annimon.tgbotsmodule.api.methods.managed;

import com.annimon.tgbotsmodule.api.methods.interfaces.UserMethod;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.managed.GetManagedBotAccessSettings;
import org.telegram.telegrambots.meta.api.objects.BotAccessSettings;

public class GetManagedBotAccessSettingsMethod implements UserMethod<GetManagedBotAccessSettingsMethod, BotAccessSettings> {

    private final GetManagedBotAccessSettings.GetManagedBotAccessSettingsBuilder<?, ?> method;

    public GetManagedBotAccessSettingsMethod() {
        this(GetManagedBotAccessSettings.builder());
    }

    public GetManagedBotAccessSettingsMethod(@NotNull GetManagedBotAccessSettings.GetManagedBotAccessSettingsBuilder<?, ?> method) {
        this.method = method;
    }

    @Override
    public Long getUserId() {
        return method.build().getUserId();
    }

    @Override
    public GetManagedBotAccessSettingsMethod setUserId(@NotNull Long userId) {
        method.userId(userId);
        return this;
    }

    @Override
    public BotAccessSettings call(@NotNull CommonAbsSender sender) {
        return sender.call(method.build());
    }

    @Override
    public CompletableFuture<BotAccessSettings> callAsync(@NotNull CommonAbsSender sender) {
        return sender.callAsync(method.build());
    }
}

package com.annimon.tgbotsmodule.api.methods.managed;

import com.annimon.tgbotsmodule.api.methods.interfaces.UserMethod;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.managed.GetManagedBotToken;

public class GetManagedBotTokenMethod implements UserMethod<GetManagedBotTokenMethod, String> {

    private final GetManagedBotToken.GetManagedBotTokenBuilder<?, ?> method;

    public GetManagedBotTokenMethod() {
        this(GetManagedBotToken.builder());
    }

    public GetManagedBotTokenMethod(@NotNull GetManagedBotToken.GetManagedBotTokenBuilder<?, ?> method) {
        this.method = method;
    }

    @Override
    public Long getUserId() {
        return method.build().getUserId();
    }

    @Override
    public GetManagedBotTokenMethod setUserId(@NotNull Long userId) {
        method.userId(userId);
        return this;
    }

    @Override
    public String call(@NotNull CommonAbsSender sender) {
        return sender.call(method.build());
    }

    @Override
    public CompletableFuture<String> callAsync(@NotNull CommonAbsSender sender) {
        return sender.callAsync(method.build());
    }
}

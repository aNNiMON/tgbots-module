package com.annimon.tgbotsmodule.api.methods.managed;

import com.annimon.tgbotsmodule.api.methods.interfaces.UserMethod;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.managed.SetManagedBotAccessSettings;

public class SetManagedBotAccessSettingsMethod implements UserMethod<SetManagedBotAccessSettingsMethod, Boolean> {

    private final SetManagedBotAccessSettings.SetManagedBotAccessSettingsBuilder<?, ?> method;

    public SetManagedBotAccessSettingsMethod() {
        this(SetManagedBotAccessSettings.builder());
    }

    public SetManagedBotAccessSettingsMethod(@NotNull SetManagedBotAccessSettings.SetManagedBotAccessSettingsBuilder<?, ?> method) {
        this.method = method;
    }

    @Override
    public Long getUserId() {
        return method.build().getUserId();
    }

    @Override
    public SetManagedBotAccessSettingsMethod setUserId(@NotNull Long userId) {
        method.userId(userId);
        return this;
    }

    public Boolean isAccessRestricted() {
        return method.build().getIsAccessRestricted();
    }

    public SetManagedBotAccessSettingsMethod setIsAccessRestricted(@NotNull Boolean isAccessRestricted) {
        method.isAccessRestricted(isAccessRestricted);
        return this;
    }

    public List<Long> getAddedUserIds() {
        return method.build().getAddedUserIds();
    }

    public SetManagedBotAccessSettingsMethod setAddedUserIds(@NotNull List<Long> addedUserIds) {
        // Builder appends to the list
        method.clearAddedUserIds();
        method.addedUserIds(addedUserIds);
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

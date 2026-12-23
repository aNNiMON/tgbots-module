package com.annimon.tgbotsmodule.api.methods.info;

import com.annimon.tgbotsmodule.api.methods.interfaces.Method;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.GetChatShareThemeBackdrops;
import org.telegram.telegrambots.meta.api.objects.chat.sharetheme.ChatShareThemeBackdrops;

public class GetChatShareThemeBackdropsMethod implements Method<ChatShareThemeBackdrops> {

    private final GetChatShareThemeBackdrops.GetChatShareThemeBackdropsBuilder<?, ?> method;

    public GetChatShareThemeBackdropsMethod() {
        this(GetChatShareThemeBackdrops.builder());
    }

    public GetChatShareThemeBackdropsMethod(@NotNull GetChatShareThemeBackdrops.GetChatShareThemeBackdropsBuilder<?, ?> method) {
        this.method = method;
    }

    @Override
    public ChatShareThemeBackdrops call(@NotNull CommonAbsSender sender) {
        return sender.call(method.build());
    }

    @Override
    public CompletableFuture<ChatShareThemeBackdrops> callAsync(@NotNull CommonAbsSender sender) {
        return sender.callAsync(method.build());
    }
}

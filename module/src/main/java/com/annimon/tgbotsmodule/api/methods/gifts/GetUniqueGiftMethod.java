package com.annimon.tgbotsmodule.api.methods.gifts;

import com.annimon.tgbotsmodule.api.methods.interfaces.Method;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.gifts.GetUniqueGift;
import org.telegram.telegrambots.meta.api.objects.gifts.UniqueGift;

public class GetUniqueGiftMethod implements Method<UniqueGift> {

    private final GetUniqueGift.GetUniqueGiftBuilder<?, ?> method;

    public GetUniqueGiftMethod() {
        this(GetUniqueGift.builder());
    }

    public GetUniqueGiftMethod(@NotNull GetUniqueGift.GetUniqueGiftBuilder<?, ?> method) {
        this.method = method;
    }

    public String getName() {
        return method.build().getName();
    }

    public GetUniqueGiftMethod setName(@NotNull String name) {
        method.name(name);
        return this;
    }

    @Override
    public UniqueGift call(@NotNull CommonAbsSender sender) {
        return sender.call(method.build());
    }

    @Override
    public CompletableFuture<UniqueGift> callAsync(@NotNull CommonAbsSender sender) {
        return sender.callAsync(method.build());
    }
}

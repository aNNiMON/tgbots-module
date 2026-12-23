package com.annimon.tgbotsmodule.api.methods.gifts;

import com.annimon.tgbotsmodule.api.methods.interfaces.BusinessConnectionMethod;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.gifts.DeleteBusinessAccountGift;

public class DeleteBusinessAccountGiftMethod implements BusinessConnectionMethod<DeleteBusinessAccountGiftMethod, Boolean> {

    private final DeleteBusinessAccountGift.DeleteBusinessAccountGiftBuilder<?, ?> method;

    public DeleteBusinessAccountGiftMethod() {
        this(DeleteBusinessAccountGift.builder());
    }

    public DeleteBusinessAccountGiftMethod(@NotNull DeleteBusinessAccountGift.DeleteBusinessAccountGiftBuilder<?, ?> method) {
        this.method = method;
    }

    @Override
    public String getBusinessConnectionId() {
        return method.build().getBusinessConnectionId();
    }

    @Override
    public DeleteBusinessAccountGiftMethod setBusinessConnectionId(String id) {
        method.businessConnectionId(id);
        return this;
    }

    public String getOwnedGiftId() {
        return method.build().getOwnedGiftId();
    }

    public DeleteBusinessAccountGiftMethod setOwnedGiftId(@NotNull String ownedGiftId) {
        method.ownedGiftId(ownedGiftId);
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

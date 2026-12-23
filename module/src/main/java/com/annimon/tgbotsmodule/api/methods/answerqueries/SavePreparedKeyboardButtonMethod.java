package com.annimon.tgbotsmodule.api.methods.answerqueries;

import com.annimon.tgbotsmodule.api.methods.interfaces.UserMethod;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.webapp.SavePreparedKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.PreparedKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;

public class SavePreparedKeyboardButtonMethod implements UserMethod<SavePreparedKeyboardButtonMethod, PreparedKeyboardButton> {

    private final SavePreparedKeyboardButton.SavePreparedKeyboardButtonBuilder<?, ?> method;

    public SavePreparedKeyboardButtonMethod() {
        this(SavePreparedKeyboardButton.builder());
    }

    public SavePreparedKeyboardButtonMethod(@NotNull SavePreparedKeyboardButton.SavePreparedKeyboardButtonBuilder<?, ?> method) {
        this.method = method;
    }

    @Override
    public Long getUserId() {
        return method.build().getUserId();
    }

    @Override
    public SavePreparedKeyboardButtonMethod setUserId(@NotNull Long userId) {
        method.userId(userId);
        return this;
    }

    public KeyboardButton getButton() {
        return method.build().getButton();
    }

    public SavePreparedKeyboardButtonMethod setButton(@NotNull KeyboardButton button) {
        method.button(button);
        return this;
    }

    @Override
    public PreparedKeyboardButton call(@NotNull CommonAbsSender sender) {
        return sender.call(method.build());
    }

    @Override
    public CompletableFuture<PreparedKeyboardButton> callAsync(@NotNull CommonAbsSender sender) {
        return sender.callAsync(method.build());
    }
}

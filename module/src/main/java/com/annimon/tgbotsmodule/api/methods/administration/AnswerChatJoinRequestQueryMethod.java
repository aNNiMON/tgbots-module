package com.annimon.tgbotsmodule.api.methods.administration;

import com.annimon.tgbotsmodule.api.methods.interfaces.Method;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.groupadministration.AnswerChatJoinRequestQuery;

public class AnswerChatJoinRequestQueryMethod implements Method<Boolean> {

    private final AnswerChatJoinRequestQuery.AnswerChatJoinRequestQueryBuilder<?, ?> method;

    public AnswerChatJoinRequestQueryMethod() {
        this(AnswerChatJoinRequestQuery.builder());
    }

    public AnswerChatJoinRequestQueryMethod(@NotNull AnswerChatJoinRequestQuery.AnswerChatJoinRequestQueryBuilder<?, ?> method) {
        this.method = method;
    }

    public String getChatJoinRequestQueryId() {
        return method.build().getChatJoinRequestQueryId();
    }

    public AnswerChatJoinRequestQueryMethod setChatJoinRequestQueryId(@NotNull String chatJoinRequestQueryId) {
        method.chatJoinRequestQueryId(chatJoinRequestQueryId);
        return this;
    }

    public String getResult() {
        return method.build().getResult();
    }

    public AnswerChatJoinRequestQueryMethod setResult(@NotNull String result) {
        method.result(result);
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

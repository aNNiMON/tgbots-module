package com.annimon.tgbotsmodule.api.methods.answerqueries;

import com.annimon.tgbotsmodule.api.methods.interfaces.Method;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.AnswerGuestQuery;
import org.telegram.telegrambots.meta.api.objects.SentGuestMessage;
import org.telegram.telegrambots.meta.api.objects.inlinequery.result.InlineQueryResult;

public class AnswerGuestQueryMethod implements Method<SentGuestMessage> {

    private final AnswerGuestQuery.AnswerGuestQueryBuilder<?, ?> method;

    public AnswerGuestQueryMethod() {
        this(AnswerGuestQuery.builder());
    }

    public AnswerGuestQueryMethod(@NotNull AnswerGuestQuery.AnswerGuestQueryBuilder<?, ?> method) {
        this.method = method;
    }

    public String getGuestQueryId() {
        return method.build().getGuestQueryId();
    }

    public AnswerGuestQueryMethod setGuestQueryId(@NotNull String guestQueryId) {
        method.guestQueryId(guestQueryId);
        return this;
    }

    public InlineQueryResult getResult() {
        return method.build().getResult();
    }

    public AnswerGuestQueryMethod setResult(@NotNull InlineQueryResult result) {
        method.result(result);
        return this;
    }

    @Override
    public SentGuestMessage call(@NotNull CommonAbsSender sender) {
        return sender.call(method.build());
    }

    @Override
    public CompletableFuture<SentGuestMessage> callAsync(@NotNull CommonAbsSender sender) {
        return sender.callAsync(method.build());
    }
}

package com.annimon.tgbotsmodule.api.methods.answerqueries;

import com.annimon.tgbotsmodule.api.methods.interfaces.Method;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.widget.AnswerWidgetQuery;

public class AnswerWidgetQueryMethod implements Method<Boolean> {

    private final AnswerWidgetQuery.AnswerWidgetQueryBuilder<?, ?> method;

    public AnswerWidgetQueryMethod() {
        this(AnswerWidgetQuery.builder());
    }

    public AnswerWidgetQueryMethod(@NotNull AnswerWidgetQuery.AnswerWidgetQueryBuilder<?, ?> method) {
        this.method = method;
    }

    public String getWidgetQueryId() {
        return method.build().getWidgetQueryId();
    }

    public AnswerWidgetQueryMethod setWidgetQueryId(@NotNull String widgetQueryId) {
        method.widgetQueryId(widgetQueryId);
        return this;
    }

    public String getData() {
        return method.build().getData();
    }

    public AnswerWidgetQueryMethod setData(String data) {
        method.data(data);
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

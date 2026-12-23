package com.annimon.tgbotsmodule.api.methods.updatingmessages;

import com.annimon.tgbotsmodule.api.methods.interfaces.Method;
import com.annimon.tgbotsmodule.services.CommonAbsSender;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditSharedWidgetData;

public class EditSharedWidgetDataMethod implements Method<Boolean> {

    private final EditSharedWidgetData.EditSharedWidgetDataBuilder<?, ?> method;

    public EditSharedWidgetDataMethod() {
        this(EditSharedWidgetData.builder());
    }

    public EditSharedWidgetDataMethod(@NotNull EditSharedWidgetData.EditSharedWidgetDataBuilder<?, ?> method) {
        this.method = method;
    }

    public String getWidgetId() {
        return method.build().getWidgetId();
    }

    public EditSharedWidgetDataMethod setWidgetId(@NotNull String widgetId) {
        method.widgetId(widgetId);
        return this;
    }

    public String getPublicData() {
        return method.build().getPublicData();
    }

    public EditSharedWidgetDataMethod setPublicData(@NotNull String publicData) {
        method.publicData(publicData);
        return this;
    }

    public Integer getCacheTime() {
        return method.build().getCacheTime();
    }

    public EditSharedWidgetDataMethod setCacheTime(Integer cacheTime) {
        method.cacheTime(cacheTime);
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

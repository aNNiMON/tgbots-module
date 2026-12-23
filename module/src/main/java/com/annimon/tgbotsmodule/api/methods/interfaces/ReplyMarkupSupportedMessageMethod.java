package com.annimon.tgbotsmodule.api.methods.interfaces;

import java.io.Serializable;

public interface ReplyMarkupSupportedMessageMethod<M extends Method, T extends Serializable>
        extends SendableMessageMethod<M, T>, ReplyMarkupMethod<M, T> {

}
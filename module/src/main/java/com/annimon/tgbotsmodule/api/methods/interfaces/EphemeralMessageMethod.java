package com.annimon.tgbotsmodule.api.methods.interfaces;

import java.io.Serializable;

public interface EphemeralMessageMethod<M extends Method, T extends Serializable>
        extends ChatMethod<M, T> {

    Long getReceiverUserId();

    M setReceiverUserId(Long receiverUserId);

    Integer getEphemeralMessageId();

    M setEphemeralMessageId(Integer ephemeralMessageId);
}

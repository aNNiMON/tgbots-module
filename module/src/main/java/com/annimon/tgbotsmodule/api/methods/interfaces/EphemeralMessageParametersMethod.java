package com.annimon.tgbotsmodule.api.methods.interfaces;

import java.io.Serializable;
import org.telegram.telegrambots.meta.api.objects.ephemeral.EphemeralMessageParameters;

public interface EphemeralMessageParametersMethod<M extends Method, T extends Serializable>
        extends ChatMethod<M, T> {

    EphemeralMessageParameters getEphemeralMessageParameters();

    M setEphemeralMessageParameters(EphemeralMessageParameters parameters);
}

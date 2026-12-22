package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class oa extends bb {
    public oa() {
        super("ERROR_NETWORK_NO_HOST_FOR_URL", 3);
    }

    @Override // io.adjoe.core.net.bb
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.NETWORK;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return null;
    }
}

package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class na extends bb {
    public na() {
        super("ERROR_NETWORK_INVALID_URL", 6);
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

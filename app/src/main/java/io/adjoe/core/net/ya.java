package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class ya extends bb {
    public ya() {
        super("UNEXPECTED_SERVER_RESPONSE", 1);
    }

    @Override // io.adjoe.core.net.bb
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.RESPONSE_FORMAT;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return "Invalid server response";
    }
}

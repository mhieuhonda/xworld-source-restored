package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class ua extends bb {
    public ua() {
        super("FRAUDED_USER", 11);
    }

    @Override // io.adjoe.core.net.bb
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.API;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return "Not available for this user";
    }
}

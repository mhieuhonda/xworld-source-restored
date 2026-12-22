package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class ta extends bb {
    public ta() {
        super("FORBIDDEN", 9);
    }

    @Override // io.adjoe.core.net.bb
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.API;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return "Invalid api key or disabled SDK";
    }
}

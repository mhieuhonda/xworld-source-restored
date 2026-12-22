package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class za extends bb {
    public za() {
        super("UNEXPECTED_STRING", 2);
    }

    @Override // io.adjoe.core.net.bb
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.RESPONSE_FORMAT;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return "Unexpected server response (string)";
    }
}

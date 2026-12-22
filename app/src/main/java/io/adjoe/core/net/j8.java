package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class j8 extends p8 {
    public j8() {
        super("GENERAL_JSON_EXCEPTION", 4);
    }

    @Override // io.adjoe.core.net.p8
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.RESPONSE_FORMAT;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return "Malformed JSON response from the server";
    }
}

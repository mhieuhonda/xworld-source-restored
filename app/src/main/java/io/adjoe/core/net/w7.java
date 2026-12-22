package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class w7 extends p8 {
    public w7() {
        super("ERROR_EVENT_REQUEST", 9);
    }

    @Override // io.adjoe.core.net.p8
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.RESPONSE_FORMAT;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return "Failed to build the user-event request body";
    }
}

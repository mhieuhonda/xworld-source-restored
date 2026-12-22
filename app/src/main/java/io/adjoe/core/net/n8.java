package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class n8 extends p8 {
    public n8() {
        super("TOS_OBJECT_NULL", 1);
    }

    @Override // io.adjoe.core.net.p8
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.RESPONSE_FORMAT;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return "Init response did not include terms of service data";
    }
}

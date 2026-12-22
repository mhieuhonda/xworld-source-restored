package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class o8 extends p8 {
    public o8() {
        super("UNABLE_TO_UNZIP_BUNDLE", 8);
    }

    @Override // io.adjoe.core.net.p8
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.RESPONSE_FORMAT;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return "Failed to unzip the downloaded bundle";
    }
}

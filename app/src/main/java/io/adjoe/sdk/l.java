package io.adjoe.sdk;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends PlaytimeException.Errors {
    public l() {
        super("INVALID_SDK_HASH", 15, null);
    }

    @Override // io.adjoe.sdk.PlaytimeException.Errors
    public final PlaytimeException.ErrorType getErrorType() {
        return PlaytimeException.ErrorType.SDK_CONFIG;
    }

    @Override // io.adjoe.sdk.PlaytimeException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "SDK hash is invalid";
    }
}

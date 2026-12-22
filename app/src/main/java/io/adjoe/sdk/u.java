package io.adjoe.sdk;

import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeNotInitializedException;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends PlaytimeNotInitializedException.Errors {
    public u() {
        super("SDK_NOT_INITIALIZED", 0, null);
    }

    @Override // io.adjoe.sdk.PlaytimeNotInitializedException.Errors
    public final PlaytimeException.ErrorType getErrorType() {
        return PlaytimeException.ErrorType.SDK_CONFIG;
    }

    @Override // io.adjoe.sdk.PlaytimeNotInitializedException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "SDK is not initialized";
    }
}

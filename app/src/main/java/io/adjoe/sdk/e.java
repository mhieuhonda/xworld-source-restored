package io.adjoe.sdk;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends PlaytimeException.Errors {
    public e() {
        super("CONTAINER_IS_NULL", 2, null);
    }

    @Override // io.adjoe.sdk.PlaytimeException.Errors
    public final PlaytimeException.ErrorType getErrorType() {
        return PlaytimeException.ErrorType.SDK_CONFIG;
    }

    @Override // io.adjoe.sdk.PlaytimeException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "Container must not be null";
    }
}

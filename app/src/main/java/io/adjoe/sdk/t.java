package io.adjoe.sdk;

import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeNotInitializedException;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends PlaytimeNotInitializedException.Errors {
    public t() {
        super("SDK_NOT_FOUND_IN_MANIFEST", 1, null);
    }

    @Override // io.adjoe.sdk.PlaytimeNotInitializedException.Errors
    public final PlaytimeException.ErrorType getErrorType() {
        return PlaytimeException.ErrorType.SDK_CONFIG;
    }

    @Override // io.adjoe.sdk.PlaytimeNotInitializedException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "Please provide the sdk_hash value in your manifest";
    }
}

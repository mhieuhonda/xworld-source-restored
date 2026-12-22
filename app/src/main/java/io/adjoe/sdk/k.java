package io.adjoe.sdk;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends PlaytimeException.Errors {
    public k() {
        super("INTERNAL_ERROR", 16, null);
    }

    @Override // io.adjoe.sdk.PlaytimeException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "An internal service error occurred.";
    }
}

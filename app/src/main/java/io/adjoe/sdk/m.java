package io.adjoe.sdk;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends PlaytimeException.Errors {
    public m() {
        super("MALFORMED_TIMESTAMP", 13, null);
    }

    @Override // io.adjoe.sdk.PlaytimeException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "Malformed Timestamp";
    }
}

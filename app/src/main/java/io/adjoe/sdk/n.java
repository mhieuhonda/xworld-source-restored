package io.adjoe.sdk;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends PlaytimeException.Errors {
    public n() {
        super("OLD_GAID_EXIST", 12, null);
    }

    @Override // io.adjoe.sdk.PlaytimeException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "Old GAID exist";
    }
}

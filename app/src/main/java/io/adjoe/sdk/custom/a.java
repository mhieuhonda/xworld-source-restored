package io.adjoe.sdk.custom;

import io.adjoe.sdk.custom.PlaytimeCustomException;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends PlaytimeCustomException.Errors {
    public a() {
        super("CUSTOM_INTEGRATION_NOT_ALLOWED", 0, null);
    }

    @Override // io.adjoe.sdk.custom.PlaytimeCustomException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "Please check with adjoe team about custom integration.";
    }
}

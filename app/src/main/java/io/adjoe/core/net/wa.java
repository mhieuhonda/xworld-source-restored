package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class wa extends bb {
    public wa() {
        super("MISMATCHED_SDK_HASH", 14);
    }

    @Override // io.adjoe.core.net.bb
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.SDK_CONFIG;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return "The SDK hash does not match the configured App ID.";
    }
}

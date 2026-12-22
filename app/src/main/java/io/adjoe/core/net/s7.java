package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class s7 extends p8 {
    public s7() {
        super("ERROR_CLICK_URL_AND_CREATIVE_SET_UUID_IS_NULL", 23);
    }

    @Override // io.adjoe.core.net.p8
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.SDK_CONFIG;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return "Partner app has no click URL or creative set UUID";
    }
}

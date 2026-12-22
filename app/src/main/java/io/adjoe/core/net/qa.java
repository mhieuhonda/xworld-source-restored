package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class qa extends bb {
    public qa() {
        super("ERROR_NETWORK_REQUEST_FAILED_DUE_TO_VPN", 15);
    }

    @Override // io.adjoe.core.net.bb
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.NETWORK_VPN;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return "Network request failed due to VPN usage";
    }
}

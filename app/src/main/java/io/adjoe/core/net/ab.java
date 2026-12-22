package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class ab extends bb {
    public ab() {
        super("VPN_USAGE_DETECTED", 10);
    }

    @Override // io.adjoe.core.net.bb
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.NETWORK_VPN;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return "Vpn usage was detected";
    }
}

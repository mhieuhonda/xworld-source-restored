package com.reown.sign.client;

import com.reown.sign.client.Sign$Model;
import com.reown.sign.client.SignInterface;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class n {
    public static void a(SignInterface.DappDelegate dappDelegate, Sign$Model.s sessionAuthenticateResponse) {
        Intrinsics.checkNotNullParameter(sessionAuthenticateResponse, "sessionAuthenticateResponse");
    }

    public static void b(SignInterface.DappDelegate dappDelegate, Sign$Model.e sessionEvent) {
        Intrinsics.checkNotNullParameter(sessionEvent, "sessionEvent");
    }
}

package com.reown.sign.client;

import com.reown.sign.client.Sign$Model;
import com.reown.sign.client.SignInterface;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class o {
    public static Function2 a(SignInterface.WalletDelegate walletDelegate) {
        return null;
    }

    public static void b(SignInterface.WalletDelegate walletDelegate, Sign$Model.f proposal) {
        Intrinsics.checkNotNullParameter(proposal, "proposal");
    }

    public static void c(SignInterface.WalletDelegate walletDelegate, Sign$Model.g request) {
        Intrinsics.checkNotNullParameter(request, "request");
    }
}

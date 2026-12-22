package com.reown.android.pairing.client;

import com.reown.android.Core;
import com.reown.android.pairing.client.PairingInterface;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class h {
    public static void a(PairingInterface.Delegate delegate, Core.Model.DeletedPairing deletedPairing) {
        Intrinsics.checkNotNullParameter(deletedPairing, "deletedPairing");
    }

    public static void b(PairingInterface.Delegate delegate, Core.Model.ExpiredPairing expiredPairing) {
        Intrinsics.checkNotNullParameter(expiredPairing, "expiredPairing");
    }

    public static void c(PairingInterface.Delegate delegate, Core.Model.PairingState pairingState) {
        Intrinsics.checkNotNullParameter(pairingState, "pairingState");
    }
}

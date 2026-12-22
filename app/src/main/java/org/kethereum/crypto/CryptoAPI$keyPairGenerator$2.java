package org.kethereum.crypto;

import ej.d;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lej/d;", "invoke", "()Lej/d;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
final class CryptoAPI$keyPairGenerator$2 extends Lambda implements Function0<d> {
    public static final CryptoAPI$keyPairGenerator$2 INSTANCE = new CryptoAPI$keyPairGenerator$2();

    public CryptoAPI$keyPairGenerator$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final d invoke() {
        return (d) a.loadClass("ec.EllipticCurveKeyPairGenerator");
    }
}

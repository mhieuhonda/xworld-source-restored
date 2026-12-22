package org.kethereum.crypto;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lej/a;", "invoke", "()Lej/a;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
final class CryptoAPI$curve$2 extends Lambda implements Function0<ej.a> {
    public static final CryptoAPI$curve$2 INSTANCE = new CryptoAPI$curve$2();

    public CryptoAPI$curve$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final ej.a invoke() {
        return (ej.a) a.loadClass("ec.EllipticCurve");
    }
}

package org.kethereum.crypto;

import ej.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lej/e;", "invoke", "()Lej/e;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
final class CryptoAPI$signer$2 extends Lambda implements Function0<e> {
    public static final CryptoAPI$signer$2 INSTANCE = new CryptoAPI$signer$2();

    public CryptoAPI$signer$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final e invoke() {
        return (e) a.loadClass("ec.EllipticCurveSigner");
    }
}

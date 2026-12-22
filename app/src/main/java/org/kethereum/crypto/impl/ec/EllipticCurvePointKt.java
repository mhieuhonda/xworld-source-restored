package org.kethereum.crypto.impl.ec;

import ej.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lorg/spongycastle/math/ec/g;", "Lej/b;", "toCurvePoint", "(Lorg/spongycastle/math/ec/g;)Lej/b;", "crypto_impl_spongycastle"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class EllipticCurvePointKt {
    @NotNull
    public static final b toCurvePoint(@NotNull g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        return new EllipticCurvePoint(gVar);
    }
}

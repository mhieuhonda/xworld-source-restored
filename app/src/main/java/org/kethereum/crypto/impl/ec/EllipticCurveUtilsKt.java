package org.kethereum.crypto.impl.ec;

import ej.c;
import java.math.BigInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u001c\u0010\t\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\b¨\u0006\n"}, d2 = {"Lej/c;", "", "a", "(Lej/c;)Z", "canonicalise", "(Lej/c;)Lej/c;", "Ljava/math/BigInteger;", "kotlin.jvm.PlatformType", "Ljava/math/BigInteger;", "HALF_CURVE_ORDER", "crypto_impl_spongycastle"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class EllipticCurveUtilsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BigInteger f36374a = EllipticCurveKt.getCURVE_PARAMS().getN().shiftRight(1);

    public static final boolean a(c cVar) {
        return cVar.getS().compareTo(f36374a) <= 0;
    }

    @NotNull
    public static final c canonicalise(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        if (a(cVar)) {
            return cVar;
        }
        BigInteger r10 = cVar.getR();
        BigInteger bigIntegerSubtract = EllipticCurveKt.getCURVE_PARAMS().getN().subtract(cVar.getS());
        Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract, "CURVE_PARAMS.n.subtract(s)");
        return new c(r10, bigIntegerSubtract);
    }
}

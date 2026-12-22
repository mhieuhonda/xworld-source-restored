package org.kethereum.crypto.impl.ec;

import ej.b;
import java.math.BigInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001d"}, d2 = {"Lorg/kethereum/crypto/impl/ec/EllipticCurvePoint;", "Lej/b;", "Lorg/spongycastle/math/ec/g;", "ecPoint", "<init>", "(Lorg/spongycastle/math/ec/g;)V", "Ljava/math/BigInteger;", "n", "mul", "(Ljava/math/BigInteger;)Lej/b;", "p", "add", "(Lej/b;)Lej/b;", "normalize", "()Lej/b;", "", "isInfinity", "()Z", "compressed", "", "encoded", "(Z)[B", "a", "Lorg/spongycastle/math/ec/g;", "getX", "()Ljava/math/BigInteger;", "x", "getY", "y", "crypto_impl_spongycastle"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class EllipticCurvePoint implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final g ecPoint;

    public EllipticCurvePoint(@NotNull g ecPoint) {
        Intrinsics.checkNotNullParameter(ecPoint, "ecPoint");
        this.ecPoint = ecPoint;
    }

    @Override // ej.b
    @NotNull
    public b add(@NotNull b p10) {
        Intrinsics.checkNotNullParameter(p10, "p");
        b curvePoint = null;
        if ((p10 instanceof EllipticCurvePoint ? (EllipticCurvePoint) p10 : null) != null) {
            g gVarAdd = this.ecPoint.add(((EllipticCurvePoint) p10).ecPoint);
            Intrinsics.checkNotNullExpressionValue(gVarAdd, "ecPoint.add(p.ecPoint)");
            curvePoint = EllipticCurvePointKt.toCurvePoint(gVarAdd);
        }
        if (curvePoint != null) {
            return curvePoint;
        }
        throw new UnsupportedOperationException("Only SpongyCurvePoint multiplication available");
    }

    @Override // ej.b
    @NotNull
    public byte[] encoded(boolean compressed) {
        byte[] encoded = this.ecPoint.getEncoded(compressed);
        Intrinsics.checkNotNullExpressionValue(encoded, "ecPoint.getEncoded(compressed)");
        return encoded;
    }

    @Override // ej.b
    @NotNull
    public BigInteger getX() {
        BigInteger bigInteger = this.ecPoint.getXCoord().toBigInteger();
        Intrinsics.checkNotNullExpressionValue(bigInteger, "ecPoint.xCoord.toBigInteger()");
        return bigInteger;
    }

    @Override // ej.b
    @NotNull
    public BigInteger getY() {
        BigInteger bigInteger = this.ecPoint.getYCoord().toBigInteger();
        Intrinsics.checkNotNullExpressionValue(bigInteger, "ecPoint.yCoord.toBigInteger()");
        return bigInteger;
    }

    @Override // ej.b
    public boolean isInfinity() {
        return this.ecPoint.isInfinity();
    }

    @Override // ej.b
    @NotNull
    public b mul(@NotNull BigInteger n10) {
        Intrinsics.checkNotNullParameter(n10, "n");
        g gVarMultiply = this.ecPoint.multiply(n10);
        Intrinsics.checkNotNullExpressionValue(gVarMultiply, "ecPoint.multiply(n)");
        return EllipticCurvePointKt.toCurvePoint(gVarMultiply);
    }

    @Override // ej.b
    @NotNull
    public b normalize() {
        g gVarNormalize = this.ecPoint.normalize();
        Intrinsics.checkNotNullExpressionValue(gVarNormalize, "ecPoint.normalize()");
        return EllipticCurvePointKt.toCurvePoint(gVarNormalize);
    }
}

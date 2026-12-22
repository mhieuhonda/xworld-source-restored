package org.spongycastle.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class l extends a {
    protected final d curve;
    protected final org.spongycastle.math.ec.endo.b glvEndomorphism;

    public l(d dVar, org.spongycastle.math.ec.endo.b bVar) {
        if (dVar == null || dVar.getOrder() == null) {
            throw new IllegalArgumentException("Need curve with known group order");
        }
        this.curve = dVar;
        this.glvEndomorphism = bVar;
    }

    @Override // org.spongycastle.math.ec.a
    public g multiplyPositive(g gVar, BigInteger bigInteger) {
        if (!this.curve.equals(gVar.getCurve())) {
            throw new IllegalStateException();
        }
        BigInteger[] bigIntegerArrDecomposeScalar = this.glvEndomorphism.decomposeScalar(bigInteger.mod(gVar.getCurve().getOrder()));
        BigInteger bigInteger2 = bigIntegerArrDecomposeScalar[0];
        BigInteger bigInteger3 = bigIntegerArrDecomposeScalar[1];
        h pointMap = this.glvEndomorphism.getPointMap();
        return this.glvEndomorphism.hasEfficientPointMap() ? b.c(gVar, bigInteger2, pointMap, bigInteger3) : b.b(gVar, bigInteger2, pointMap.map(gVar), bigInteger3);
    }
}

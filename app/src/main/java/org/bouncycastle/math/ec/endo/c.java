package org.bouncycastle.math.ec.endo;

import java.math.BigInteger;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.math.ec.p;
import org.bouncycastle.math.ec.q;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {
    public static final String PRECOMP_NAME = "bc_endo";

    public class a implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ org.bouncycastle.math.ec.endo.a f35769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ i f35770b;

        public a(org.bouncycastle.math.ec.endo.a aVar, i iVar) {
            this.f35769a = aVar;
            this.f35770b = iVar;
        }

        public final boolean a(b bVar, org.bouncycastle.math.ec.endo.a aVar) {
            return (bVar == null || bVar.getEndomorphism() != aVar || bVar.getMappedPoint() == null) ? false : true;
        }

        @Override // org.bouncycastle.math.ec.p
        public q precompute(q qVar) {
            b bVar = qVar instanceof b ? (b) qVar : null;
            if (a(bVar, this.f35769a)) {
                return bVar;
            }
            i map = this.f35769a.getPointMap().map(this.f35770b);
            b bVar2 = new b();
            bVar2.setEndomorphism(this.f35769a);
            bVar2.setMappedPoint(map);
            return bVar2;
        }
    }

    public static BigInteger a(BigInteger bigInteger, BigInteger bigInteger2, int i10) {
        boolean z10 = bigInteger2.signum() < 0;
        BigInteger bigIntegerMultiply = bigInteger.multiply(bigInteger2.abs());
        boolean zTestBit = bigIntegerMultiply.testBit(i10 - 1);
        BigInteger bigIntegerShiftRight = bigIntegerMultiply.shiftRight(i10);
        if (zTestBit) {
            bigIntegerShiftRight = bigIntegerShiftRight.add(org.bouncycastle.math.ec.d.ONE);
        }
        return z10 ? bigIntegerShiftRight.negate() : bigIntegerShiftRight;
    }

    public static BigInteger[] decomposeScalar(g gVar, BigInteger bigInteger) {
        int bits = gVar.getBits();
        BigInteger bigIntegerA = a(bigInteger, gVar.getG1(), bits);
        BigInteger bigIntegerA2 = a(bigInteger, gVar.getG2(), bits);
        return new BigInteger[]{bigInteger.subtract(bigIntegerA.multiply(gVar.getV1A()).add(bigIntegerA2.multiply(gVar.getV2A()))), bigIntegerA.multiply(gVar.getV1B()).add(bigIntegerA2.multiply(gVar.getV2B())).negate()};
    }

    public static i mapPoint(org.bouncycastle.math.ec.endo.a aVar, i iVar) {
        return ((b) iVar.getCurve().precompute(iVar, PRECOMP_NAME, new a(aVar, iVar))).getMappedPoint();
    }
}

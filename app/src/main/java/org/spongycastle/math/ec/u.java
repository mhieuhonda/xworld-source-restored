package org.spongycastle.math.ec;

import java.math.BigInteger;
import org.spongycastle.math.ec.d;
import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
public class u extends a {
    public static g.a a(g.a aVar, byte[] bArr, n nVar) {
        g.a[] preComp;
        d.a aVar2 = (d.a) aVar.getCurve();
        byte bByteValue = aVar2.getA().toBigInteger().byteValue();
        if (nVar == null || !(nVar instanceof v)) {
            preComp = q.getPreComp(aVar, bByteValue);
            v vVar = new v();
            vVar.setPreComp(preComp);
            aVar2.setPreCompInfo(aVar, "bc_wtnaf", vVar);
        } else {
            preComp = ((v) nVar).getPreComp();
        }
        g.a[] aVarArr = new g.a[preComp.length];
        for (int i10 = 0; i10 < preComp.length; i10++) {
            aVarArr[i10] = (g.a) preComp[i10].negate();
        }
        g.a aVar3 = (g.a) aVar.getCurve().getInfinity();
        int i11 = 0;
        for (int length = bArr.length - 1; length >= 0; length--) {
            i11++;
            byte b10 = bArr[length];
            if (b10 != 0) {
                aVar3 = (g.a) aVar3.tauPow(i11).add(b10 > 0 ? preComp[b10 >>> 1] : aVarArr[(-b10) >>> 1]);
                i11 = 0;
            }
        }
        return i11 > 0 ? aVar3.tauPow(i11) : aVar3;
    }

    public final g.a b(g.a aVar, w wVar, n nVar, byte b10, byte b11) {
        return a(aVar, q.tauAdicWNaf(b11, wVar, (byte) 4, BigInteger.valueOf(16L), q.getTw(b11, 4), b10 == 0 ? q.alpha0 : q.alpha1), nVar);
    }

    @Override // org.spongycastle.math.ec.a
    public g multiplyPositive(g gVar, BigInteger bigInteger) {
        if (!(gVar instanceof g.a)) {
            throw new IllegalArgumentException("Only ECPoint.AbstractF2m can be used in WTauNafMultiplier");
        }
        g.a aVar = (g.a) gVar;
        d.a aVar2 = (d.a) aVar.getCurve();
        int fieldSize = aVar2.getFieldSize();
        byte bByteValue = aVar2.getA().toBigInteger().byteValue();
        byte mu = q.getMu(bByteValue);
        return b(aVar, q.partModReduction(bigInteger, fieldSize, bByteValue, aVar2.b(), mu, (byte) 10), aVar2.getPreCompInfo(aVar, "bc_wtnaf"), bByteValue, mu);
    }
}

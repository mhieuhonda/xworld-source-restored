package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.i;

/* JADX INFO: loaded from: classes7.dex */
public class y extends b {

    public class a implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i.b f35815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ byte f35816b;

        public a(i.b bVar, byte b10) {
            this.f35815a = bVar;
            this.f35816b = b10;
        }

        @Override // org.bouncycastle.math.ec.p
        public q precompute(q qVar) {
            if (qVar instanceof z) {
                return qVar;
            }
            z zVar = new z();
            zVar.setPreComp(t.getPreComp(this.f35815a, this.f35816b));
            return zVar;
        }
    }

    public static i.b a(i.b bVar, byte[] bArr) {
        e.b bVar2 = (e.b) bVar.getCurve();
        i.b[] preComp = ((z) bVar2.precompute(bVar, "bc_wtnaf", new a(bVar, bVar2.getA().toBigInteger().byteValue()))).getPreComp();
        i.b[] bVarArr = new i.b[preComp.length];
        for (int i10 = 0; i10 < preComp.length; i10++) {
            bVarArr[i10] = (i.b) preComp[i10].negate();
        }
        i.b bVar3 = (i.b) bVar.getCurve().getInfinity();
        int i11 = 0;
        for (int length = bArr.length - 1; length >= 0; length--) {
            i11++;
            byte b10 = bArr[length];
            if (b10 != 0) {
                bVar3 = (i.b) bVar3.tauPow(i11).add(b10 > 0 ? preComp[b10 >>> 1] : bVarArr[(-b10) >>> 1]);
                i11 = 0;
            }
        }
        return i11 > 0 ? bVar3.tauPow(i11) : bVar3;
    }

    public final i.b b(i.b bVar, a0 a0Var, byte b10, byte b11) {
        return a(bVar, t.tauAdicWNaf(b11, a0Var, 4, t.getTw(b11, 4).intValue(), b10 == 0 ? t.alpha0 : t.alpha1));
    }

    @Override // org.bouncycastle.math.ec.b
    public i multiplyPositive(i iVar, BigInteger bigInteger) {
        if (!(iVar instanceof i.b)) {
            throw new IllegalArgumentException("Only ECPoint.AbstractF2m can be used in WTauNafMultiplier");
        }
        i.b bVar = (i.b) iVar;
        e.b bVar2 = (e.b) bVar.getCurve();
        byte bByteValue = bVar2.getA().toBigInteger().byteValue();
        byte mu = t.getMu(bByteValue);
        return b(bVar, t.partModReduction(bVar2, bigInteger, bByteValue, mu, (byte) 10), bByteValue, mu);
    }
}

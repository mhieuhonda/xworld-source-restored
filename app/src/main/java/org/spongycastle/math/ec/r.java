package org.spongycastle.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class r extends a {
    public int getWindowSize(int i10) {
        return t.getWindowSize(i10);
    }

    @Override // org.spongycastle.math.ec.a
    public g multiplyPositive(g gVar, BigInteger bigInteger) {
        g gVarAdd;
        int iMax = Math.max(2, Math.min(16, getWindowSize(bigInteger.bitLength())));
        s sVarPrecompute = t.precompute(gVar, iMax, true);
        g[] preComp = sVarPrecompute.getPreComp();
        g[] preCompNeg = sVarPrecompute.getPreCompNeg();
        int[] iArrGenerateCompactWindowNaf = t.generateCompactWindowNaf(iMax, bigInteger);
        g infinity = gVar.getCurve().getInfinity();
        int length = iArrGenerateCompactWindowNaf.length;
        if (length > 1) {
            length--;
            int i10 = iArrGenerateCompactWindowNaf[length];
            int i11 = i10 >> 16;
            int i12 = i10 & 65535;
            int iAbs = Math.abs(i11);
            g[] gVarArr = i11 < 0 ? preCompNeg : preComp;
            if ((iAbs << 2) < (1 << iMax)) {
                byte b10 = m.f37073g[iAbs];
                int i13 = iMax - b10;
                gVarAdd = gVarArr[((1 << (iMax - 1)) - 1) >>> 1].add(gVarArr[(((iAbs ^ (1 << (b10 - 1))) << i13) + 1) >>> 1]);
                i12 -= i13;
            } else {
                gVarAdd = gVarArr[iAbs >>> 1];
            }
            infinity = gVarAdd.timesPow2(i12);
        }
        while (length > 0) {
            length--;
            int i14 = iArrGenerateCompactWindowNaf[length];
            int i15 = i14 >> 16;
            infinity = infinity.twicePlus((i15 < 0 ? preCompNeg : preComp)[Math.abs(i15) >>> 1]).timesPow2(i14 & 65535);
        }
        return infinity;
    }
}

package org.bouncycastle.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class v extends b {
    @Override // org.bouncycastle.math.ec.b
    public i multiplyPositive(i iVar, BigInteger bigInteger) {
        i iVarAdd;
        w wVarPrecompute = x.precompute(iVar, x.getWindowSize(bigInteger.bitLength()), true);
        i[] preComp = wVarPrecompute.getPreComp();
        i[] preCompNeg = wVarPrecompute.getPreCompNeg();
        int width = wVarPrecompute.getWidth();
        int[] iArrGenerateCompactWindowNaf = x.generateCompactWindowNaf(width, bigInteger);
        i infinity = iVar.getCurve().getInfinity();
        int length = iArrGenerateCompactWindowNaf.length;
        if (length > 1) {
            length--;
            int i10 = iArrGenerateCompactWindowNaf[length];
            int i11 = i10 >> 16;
            int i12 = i10 & 65535;
            int iAbs = Math.abs(i11);
            i[] iVarArr = i11 < 0 ? preCompNeg : preComp;
            if ((iAbs << 2) < (1 << width)) {
                int iNumberOfLeadingZeros = org.bouncycastle.util.i.numberOfLeadingZeros(iAbs);
                int i13 = width - (32 - iNumberOfLeadingZeros);
                iVarAdd = iVarArr[((1 << (width - 1)) - 1) >>> 1].add(iVarArr[(((iAbs ^ (1 << (31 - iNumberOfLeadingZeros))) << i13) + 1) >>> 1]);
                i12 -= i13;
            } else {
                iVarAdd = iVarArr[iAbs >>> 1];
            }
            infinity = iVarAdd.timesPow2(i12);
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

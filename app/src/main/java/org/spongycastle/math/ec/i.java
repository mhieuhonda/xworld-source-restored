package org.spongycastle.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class i extends a {
    public int getWidthForCombSize(int i10) {
        return i10 > 257 ? 6 : 5;
    }

    @Override // org.spongycastle.math.ec.a
    public g multiplyPositive(g gVar, BigInteger bigInteger) {
        d curve = gVar.getCurve();
        int combSize = k.getCombSize(curve);
        if (bigInteger.bitLength() > combSize) {
            throw new IllegalStateException("fixed-point comb doesn't support scalars larger than the curve order");
        }
        j jVarPrecompute = k.precompute(gVar, getWidthForCombSize(combSize));
        g[] preComp = jVarPrecompute.getPreComp();
        int width = jVarPrecompute.getWidth();
        int i10 = ((combSize + width) - 1) / width;
        g infinity = curve.getInfinity();
        int i11 = (width * i10) - 1;
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = 0;
            for (int i14 = i11 - i12; i14 >= 0; i14 -= i10) {
                i13 <<= 1;
                if (bigInteger.testBit(i14)) {
                    i13 |= 1;
                }
            }
            infinity = infinity.twicePlus(preComp[i13]);
        }
        return infinity.add(jVarPrecompute.getOffset());
    }
}

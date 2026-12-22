package org.spongycastle.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class k {
    public static final String PRECOMP_NAME = "bc_fixed_point";

    public static int getCombSize(d dVar) {
        BigInteger order = dVar.getOrder();
        return order == null ? dVar.getFieldSize() + 1 : order.bitLength();
    }

    public static j getFixedPointPreCompInfo(n nVar) {
        return (nVar == null || !(nVar instanceof j)) ? new j() : (j) nVar;
    }

    public static j precompute(g gVar, int i10) {
        d curve = gVar.getCurve();
        int i11 = 1 << i10;
        j fixedPointPreCompInfo = getFixedPointPreCompInfo(curve.getPreCompInfo(gVar, "bc_fixed_point"));
        g[] preComp = fixedPointPreCompInfo.getPreComp();
        if (preComp != null && preComp.length >= i11) {
            return fixedPointPreCompInfo;
        }
        int combSize = ((getCombSize(curve) + i10) - 1) / i10;
        g[] gVarArr = new g[i10 + 1];
        gVarArr[0] = gVar;
        for (int i12 = 1; i12 < i10; i12++) {
            gVarArr[i12] = gVarArr[i12 - 1].timesPow2(combSize);
        }
        gVarArr[i10] = gVarArr[0].subtract(gVarArr[1]);
        curve.normalizeAll(gVarArr);
        g[] gVarArr2 = new g[i11];
        gVarArr2[0] = gVarArr[0];
        for (int i13 = i10 - 1; i13 >= 0; i13--) {
            g gVar2 = gVarArr[i13];
            int i14 = 1 << i13;
            for (int i15 = i14; i15 < i11; i15 += i14 << 1) {
                gVarArr2[i15] = gVarArr2[i15 - i14].add(gVar2);
            }
        }
        curve.normalizeAll(gVarArr2);
        fixedPointPreCompInfo.setOffset(gVarArr[i10]);
        fixedPointPreCompInfo.setPreComp(gVarArr2);
        fixedPointPreCompInfo.setWidth(i10);
        curve.setPreCompInfo(gVar, "bc_fixed_point", fixedPointPreCompInfo);
        return fixedPointPreCompInfo;
    }
}

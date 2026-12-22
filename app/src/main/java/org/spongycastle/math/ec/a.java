package org.spongycastle.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements f {
    @Override // org.spongycastle.math.ec.f
    public g multiply(g gVar, BigInteger bigInteger) {
        int iSignum = bigInteger.signum();
        if (iSignum == 0 || gVar.isInfinity()) {
            return gVar.getCurve().getInfinity();
        }
        g gVarMultiplyPositive = multiplyPositive(gVar, bigInteger.abs());
        if (iSignum <= 0) {
            gVarMultiplyPositive = gVarMultiplyPositive.negate();
        }
        return b.validatePoint(gVarMultiplyPositive);
    }

    public abstract g multiplyPositive(g gVar, BigInteger bigInteger);
}

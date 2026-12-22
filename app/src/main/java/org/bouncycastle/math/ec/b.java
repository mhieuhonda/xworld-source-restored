package org.bouncycastle.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b implements h {
    public i checkResult(i iVar) {
        return c.a(iVar);
    }

    @Override // org.bouncycastle.math.ec.h
    public i multiply(i iVar, BigInteger bigInteger) {
        int iSignum = bigInteger.signum();
        if (iSignum == 0 || iVar.isInfinity()) {
            return iVar.getCurve().getInfinity();
        }
        i iVarMultiplyPositive = multiplyPositive(iVar, bigInteger.abs());
        if (iSignum <= 0) {
            iVarMultiplyPositive = iVarMultiplyPositive.negate();
        }
        return checkResult(iVarMultiplyPositive);
    }

    public abstract i multiplyPositive(i iVar, BigInteger bigInteger);
}

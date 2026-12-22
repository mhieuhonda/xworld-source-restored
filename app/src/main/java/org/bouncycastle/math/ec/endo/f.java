package org.bouncycastle.math.ec.endo;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class f {
    protected final BigInteger beta;
    protected final BigInteger lambda;
    protected final g splitParams;

    public f(BigInteger bigInteger, BigInteger bigInteger2, g gVar) {
        this.beta = bigInteger;
        this.lambda = bigInteger2;
        this.splitParams = gVar;
    }

    public BigInteger getBeta() {
        return this.beta;
    }

    public BigInteger getLambda() {
        return this.lambda;
    }

    public g getSplitParams() {
        return this.splitParams;
    }
}

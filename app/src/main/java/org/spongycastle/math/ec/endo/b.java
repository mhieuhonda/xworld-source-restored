package org.spongycastle.math.ec.endo;

import java.math.BigInteger;
import org.spongycastle.math.ec.h;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends a {
    BigInteger[] decomposeScalar(BigInteger bigInteger);

    @Override // org.spongycastle.math.ec.endo.a
    /* synthetic */ h getPointMap();

    @Override // org.spongycastle.math.ec.endo.a
    /* synthetic */ boolean hasEfficientPointMap();
}

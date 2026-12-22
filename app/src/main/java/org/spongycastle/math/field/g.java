package org.spongycastle.math.field;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public interface g extends a {
    @Override // org.spongycastle.math.field.a, org.spongycastle.math.field.b
    /* synthetic */ BigInteger getCharacteristic();

    @Override // org.spongycastle.math.field.a
    /* synthetic */ int getDegree();

    @Override // org.spongycastle.math.field.a, org.spongycastle.math.field.b
    /* synthetic */ int getDimension();

    f getMinimalPolynomial();

    @Override // org.spongycastle.math.field.a
    /* synthetic */ b getSubfield();
}

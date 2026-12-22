package org.spongycastle.math.field;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public interface a extends b {
    @Override // org.spongycastle.math.field.b
    /* synthetic */ BigInteger getCharacteristic();

    int getDegree();

    @Override // org.spongycastle.math.field.b
    /* synthetic */ int getDimension();

    b getSubfield();
}

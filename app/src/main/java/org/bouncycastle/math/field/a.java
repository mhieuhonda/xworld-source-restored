package org.bouncycastle.math.field;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public interface a extends b {
    @Override // org.bouncycastle.math.field.b
    /* synthetic */ BigInteger getCharacteristic();

    int getDegree();

    @Override // org.bouncycastle.math.field.b
    /* synthetic */ int getDimension();

    b getSubfield();
}

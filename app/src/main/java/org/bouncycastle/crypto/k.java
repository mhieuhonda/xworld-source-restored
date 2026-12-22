package org.bouncycastle.crypto;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public interface k extends j {
    @Override // org.bouncycastle.crypto.j
    /* synthetic */ BigInteger[] generateSignature(byte[] bArr);

    BigInteger getOrder();

    @Override // org.bouncycastle.crypto.j
    /* synthetic */ void init(boolean z10, f fVar);

    @Override // org.bouncycastle.crypto.j
    /* synthetic */ boolean verifySignature(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2);
}

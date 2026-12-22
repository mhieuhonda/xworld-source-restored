package org.bouncycastle.crypto;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public interface j {
    BigInteger[] generateSignature(byte[] bArr);

    void init(boolean z10, f fVar);

    boolean verifySignature(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2);
}

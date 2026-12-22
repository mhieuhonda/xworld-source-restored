package org.spongycastle.crypto;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public interface i {
    BigInteger[] generateSignature(byte[] bArr);

    void init(boolean z10, h hVar);

    boolean verifySignature(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2);
}

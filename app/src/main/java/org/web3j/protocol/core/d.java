package org.web3j.protocol.core;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class d {
    public static e a(String str) {
        return DefaultBlockParameterName.fromString(str);
    }

    public static e b(BigInteger bigInteger) {
        BigInteger bigInteger2 = BigInteger.ZERO;
        if (bigInteger2.compareTo(bigInteger) >= 0) {
            bigInteger = bigInteger2;
        }
        return new f(bigInteger);
    }
}

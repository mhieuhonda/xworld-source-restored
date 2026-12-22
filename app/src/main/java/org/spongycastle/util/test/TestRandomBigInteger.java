package org.spongycastle.util.test;

import java.math.BigInteger;
import org.spongycastle.util.b;
import org.spongycastle.util.test.FixedSecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class TestRandomBigInteger extends FixedSecureRandom {
    public TestRandomBigInteger(String str) {
        this(str, 10);
    }

    public TestRandomBigInteger(String str, int i10) {
        super(new FixedSecureRandom.c[]{new FixedSecureRandom.a(b.asUnsignedByteArray(new BigInteger(str, i10)))});
    }

    public TestRandomBigInteger(byte[] bArr) {
        super(new FixedSecureRandom.c[]{new FixedSecureRandom.a(bArr)});
    }

    public TestRandomBigInteger(int i10, byte[] bArr) {
        super(new FixedSecureRandom.c[]{new FixedSecureRandom.a(i10, bArr)});
    }
}

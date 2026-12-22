package org.spongycastle.util.test;

import org.spongycastle.util.encoders.d;
import org.spongycastle.util.test.FixedSecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class TestRandomData extends FixedSecureRandom {
    public TestRandomData(String str) {
        super(new FixedSecureRandom.c[]{new FixedSecureRandom.b(d.decode(str))});
    }

    public TestRandomData(byte[] bArr) {
        super(new FixedSecureRandom.c[]{new FixedSecureRandom.b(bArr)});
    }
}

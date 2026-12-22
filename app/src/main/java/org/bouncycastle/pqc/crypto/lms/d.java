package org.bouncycastle.pqc.crypto.lms;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class d extends org.bouncycastle.crypto.q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p[] f35927c;

    public d(p[] pVarArr, SecureRandom secureRandom) {
        super(secureRandom, v.c(pVarArr[0]));
        if (pVarArr.length == 0 || pVarArr.length > 8) {
            throw new IllegalArgumentException("lmsParameters length should be between 1 and 8 inclusive");
        }
        this.f35927c = pVarArr;
    }

    public int getDepth() {
        return this.f35927c.length;
    }

    public p[] getLmsParameters() {
        return this.f35927c;
    }
}

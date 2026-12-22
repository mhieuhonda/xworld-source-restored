package org.spongycastle.crypto;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SecureRandom f36828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36829b;

    public n(SecureRandom secureRandom, int i10) {
        this.f36828a = secureRandom;
        this.f36829b = i10;
    }

    public SecureRandom getRandom() {
        return this.f36828a;
    }

    public int getStrength() {
        return this.f36829b;
    }
}

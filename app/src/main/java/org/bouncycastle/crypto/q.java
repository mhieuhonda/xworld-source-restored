package org.bouncycastle.crypto;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SecureRandom f35300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35301b;

    public q(SecureRandom secureRandom, int i10) {
        this.f35300a = i.getSecureRandom(secureRandom);
        this.f35301b = i10;
    }

    public SecureRandom getRandom() {
        return this.f35300a;
    }

    public int getStrength() {
        return this.f35301b;
    }
}

package eg;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class q0 implements org.bouncycastle.crypto.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SecureRandom f24495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.bouncycastle.crypto.f f24496b;

    public q0(org.bouncycastle.crypto.f fVar) {
        this(fVar, null);
    }

    public org.bouncycastle.crypto.f getParameters() {
        return this.f24496b;
    }

    public SecureRandom getRandom() {
        return this.f24495a;
    }

    public q0(org.bouncycastle.crypto.f fVar, SecureRandom secureRandom) {
        this.f24495a = org.bouncycastle.crypto.i.getSecureRandom(secureRandom);
        this.f24496b = fVar;
    }
}

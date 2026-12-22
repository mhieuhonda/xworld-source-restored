package il;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class g0 implements org.spongycastle.crypto.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SecureRandom f25743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.spongycastle.crypto.h f25744b;

    public g0(org.spongycastle.crypto.h hVar, SecureRandom secureRandom) {
        this.f25743a = secureRandom;
        this.f25744b = hVar;
    }

    public org.spongycastle.crypto.h getParameters() {
        return this.f25744b;
    }

    public SecureRandom getRandom() {
        return this.f25743a;
    }

    public g0(org.spongycastle.crypto.h hVar) {
        this(hVar, new SecureRandom());
    }
}

package il;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class n extends org.spongycastle.crypto.n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f25773c;

    public n(m mVar, SecureRandom secureRandom) {
        super(secureRandom, mVar.getN().bitLength());
        this.f25773c = mVar;
    }

    public m getDomainParameters() {
        return this.f25773c;
    }
}

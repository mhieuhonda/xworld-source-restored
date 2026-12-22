package bg;

import eg.w;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CryptoServicePurpose;
import org.bouncycastle.crypto.i;
import org.bouncycastle.crypto.q;

/* JADX INFO: loaded from: classes7.dex */
public class a implements org.bouncycastle.crypto.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SecureRandom f16194a;

    @Override // org.bouncycastle.crypto.b
    public org.bouncycastle.crypto.a generateKeyPair() {
        w wVar = new w(this.f16194a);
        return new org.bouncycastle.crypto.a((eg.b) wVar.generatePublicKey(), (eg.b) wVar);
    }

    @Override // org.bouncycastle.crypto.b
    public void init(q qVar) {
        this.f16194a = qVar.getRandom();
        i.checkConstraints(new zf.b("Ed25519KeyGen", 128, null, CryptoServicePurpose.KEYGEN));
    }
}

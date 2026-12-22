package org.bouncycastle.jcajce.provider.digest;

/* JADX INFO: loaded from: classes7.dex */
public class b extends a implements Cloneable {
    public b() {
        super(new org.bouncycastle.crypto.digests.a(256));
    }

    @Override // java.security.MessageDigest, java.security.MessageDigestSpi
    public Object clone() throws CloneNotSupportedException {
        b bVar = (b) super.clone();
        bVar.digest = new org.bouncycastle.crypto.digests.a((org.bouncycastle.crypto.digests.a) this.digest);
        return bVar;
    }
}

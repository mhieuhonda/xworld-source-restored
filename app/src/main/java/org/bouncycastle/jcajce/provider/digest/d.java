package org.bouncycastle.jcajce.provider.digest;

/* JADX INFO: loaded from: classes7.dex */
public class d extends a implements Cloneable {
    public d(int i10) {
        super(new org.bouncycastle.crypto.digests.d(i10));
    }

    @Override // java.security.MessageDigest, java.security.MessageDigestSpi
    public Object clone() throws CloneNotSupportedException {
        a aVar = (a) super.clone();
        aVar.digest = new org.bouncycastle.crypto.digests.d((org.bouncycastle.crypto.digests.d) this.digest);
        return aVar;
    }
}

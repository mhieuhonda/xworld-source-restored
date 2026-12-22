package org.spongycastle.jcajce.provider.digest;

/* JADX INFO: loaded from: classes7.dex */
public class c extends a implements Cloneable {
    public c(int i10) {
        super(new org.spongycastle.crypto.digests.c(i10));
    }

    @Override // java.security.MessageDigest, java.security.MessageDigestSpi
    public Object clone() throws CloneNotSupportedException {
        a aVar = (a) super.clone();
        aVar.digest = new org.spongycastle.crypto.digests.c((org.spongycastle.crypto.digests.c) this.digest);
        return aVar;
    }
}

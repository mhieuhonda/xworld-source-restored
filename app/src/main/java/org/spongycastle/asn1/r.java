package org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class r extends m {
    public static r fromByteArray(byte[] bArr) throws IOException {
        j jVar = new j(bArr);
        try {
            r object = jVar.readObject();
            if (jVar.available() == 0) {
                return object;
            }
            throw new IOException("Extra data detected in stream");
        } catch (ClassCastException unused) {
            throw new IOException("cannot recognise object in stream");
        }
    }

    public abstract boolean asn1Equals(r rVar);

    public abstract int b();

    public r c() {
        return this;
    }

    public r d() {
        return this;
    }

    public abstract void encode(q qVar);

    @Override // org.spongycastle.asn1.m
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && asn1Equals(((f) obj).toASN1Primitive());
    }

    @Override // org.spongycastle.asn1.m
    public abstract int hashCode();

    public abstract boolean isConstructed();

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        return this;
    }
}

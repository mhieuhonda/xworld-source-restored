package org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class l0 implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f36614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public w f36616c;

    public l0(boolean z10, int i10, w wVar) {
        this.f36614a = z10;
        this.f36615b = i10;
        this.f36616c = wVar;
    }

    @Override // org.spongycastle.asn1.z, org.spongycastle.asn1.u1
    public r getLoadedObject() throws IOException {
        return this.f36616c.c(this.f36614a, this.f36615b);
    }

    @Override // org.spongycastle.asn1.z
    public f getObjectParser(int i10, boolean z10) throws IOException {
        if (!z10) {
            return this.f36616c.a(this.f36614a, i10);
        }
        if (this.f36614a) {
            return this.f36616c.readObject();
        }
        throw new IOException("Explicit tags must be constructed (see X.690 8.14.2)");
    }

    @Override // org.spongycastle.asn1.z
    public int getTagNo() {
        return this.f36615b;
    }

    public boolean isConstructed() {
        return this.f36614a;
    }

    @Override // org.spongycastle.asn1.z, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        try {
            return getLoadedObject();
        } catch (IOException e10) {
            throw new ASN1ParsingException(e10.getMessage());
        }
    }
}

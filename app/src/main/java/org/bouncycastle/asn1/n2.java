package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class n2 implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f0 f35043a;

    public n2(f0 f0Var) {
        this.f35043a = f0Var;
    }

    @Override // org.bouncycastle.asn1.e0, org.bouncycastle.asn1.r2
    public y getLoadedObject() throws IOException {
        return i2.b(this.f35043a.j());
    }

    @Override // org.bouncycastle.asn1.e0
    public f readObject() throws IOException {
        return this.f35043a.readObject();
    }

    @Override // org.bouncycastle.asn1.e0, org.bouncycastle.asn1.f
    public y toASN1Primitive() {
        try {
            return getLoadedObject();
        } catch (IOException e10) {
            throw new ASN1ParsingException(e10.getMessage(), e10);
        }
    }
}

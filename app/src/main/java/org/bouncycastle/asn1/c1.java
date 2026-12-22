package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class c1 implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f0 f34974a;

    public c1(f0 f0Var) {
        this.f34974a = f0Var;
    }

    public static b1 a(f0 f0Var) {
        return new b1(f0Var.j());
    }

    @Override // org.bouncycastle.asn1.e0, org.bouncycastle.asn1.r2
    public y getLoadedObject() throws IOException {
        return a(this.f34974a);
    }

    @Override // org.bouncycastle.asn1.e0
    public f readObject() throws IOException {
        return this.f34974a.readObject();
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

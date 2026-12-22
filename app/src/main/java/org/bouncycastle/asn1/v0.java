package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class v0 implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f0 f35087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f1 f35088b;

    public v0(f0 f0Var) {
        this.f35087a = f0Var;
    }

    public static u0 a(f0 f0Var) {
        f1 f1Var = new f1(f0Var, false);
        return new u0(oi.a.readAll(f1Var), f1Var.e());
    }

    @Override // org.bouncycastle.asn1.c
    public InputStream getBitStream() throws IOException {
        f1 f1Var = new f1(this.f35087a, false);
        this.f35088b = f1Var;
        return f1Var;
    }

    @Override // org.bouncycastle.asn1.c, org.bouncycastle.asn1.r2
    public y getLoadedObject() throws IOException {
        return a(this.f35087a);
    }

    @Override // org.bouncycastle.asn1.c
    public InputStream getOctetStream() throws IOException {
        f1 f1Var = new f1(this.f35087a, true);
        this.f35088b = f1Var;
        return f1Var;
    }

    @Override // org.bouncycastle.asn1.c
    public int getPadBits() {
        return this.f35088b.e();
    }

    @Override // org.bouncycastle.asn1.c, org.bouncycastle.asn1.f
    public y toASN1Primitive() {
        try {
            return getLoadedObject();
        } catch (IOException e10) {
            throw new ASN1ParsingException("IOException converting stream to byte array: " + e10.getMessage(), e10);
        }
    }
}

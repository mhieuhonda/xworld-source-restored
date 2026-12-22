package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class y0 implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f0 f35167a;

    public y0(f0 f0Var) {
        this.f35167a = f0Var;
    }

    public static x0 a(f0 f0Var) {
        return new x0(oi.a.readAll(new g1(f0Var)));
    }

    @Override // org.bouncycastle.asn1.w, org.bouncycastle.asn1.r2
    public y getLoadedObject() throws IOException {
        return a(this.f35167a);
    }

    @Override // org.bouncycastle.asn1.w
    public InputStream getOctetStream() {
        return new g1(this.f35167a);
    }

    @Override // org.bouncycastle.asn1.w, org.bouncycastle.asn1.f
    public y toASN1Primitive() {
        try {
            return getLoadedObject();
        } catch (IOException e10) {
            throw new ASN1ParsingException("IOException converting stream to byte array: " + e10.getMessage(), e10);
        }
    }
}

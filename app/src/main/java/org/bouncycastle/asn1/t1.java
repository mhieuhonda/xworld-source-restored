package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class t1 implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q2 f35072a;

    public t1(q2 q2Var) {
        this.f35072a = q2Var;
    }

    @Override // org.bouncycastle.asn1.w, org.bouncycastle.asn1.r2
    public y getLoadedObject() throws IOException {
        return new s1(this.f35072a.g());
    }

    @Override // org.bouncycastle.asn1.w
    public InputStream getOctetStream() {
        return this.f35072a;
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
